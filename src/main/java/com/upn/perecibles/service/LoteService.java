package com.upn.perecibles.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.upn.perecibles.dto.LoteDTO;
import com.upn.perecibles.model.EstadoLote;
import com.upn.perecibles.model.Lote;
import com.upn.perecibles.model.Producto;
import com.upn.perecibles.model.Proveedor;
import com.upn.perecibles.repository.LoteRepository;
import com.upn.perecibles.repository.ProductoRepository;
import com.upn.perecibles.repository.ProveedorRepository;

@Service
public class LoteService {

	@Autowired
	private LoteRepository repo;
	@Autowired
	private ProductoRepository productoRepo;
	@Autowired
	private ProveedorRepository proveedorRepo;
	@Autowired
	private BitacoraService bitacora;

	@Transactional(readOnly = true)
	public List<LoteDTO> listar() {
		return repo.findAll().stream().map(this::toDTO).toList();
	}

	/** CUS05 - Registrar recepcion de lote (RF01, RF16, RF23). */
	@Transactional
	public void saveLote(Lote l) {

		// --- NUEVA VALIDACIÓN PARA EVITAR DUPLICADOS ---
		if (repo.existsByNumeroLote(l.getNumeroLote())) {
			throw new IllegalArgumentException("El número de lote " + l.getNumeroLote() + " ya está registrado en el sistema.");
		}
		// -----------------------------------------------

		if (l.getProducto() == null || l.getProducto().getId() == null)
			throw new IllegalArgumentException("Seleccione el producto.");
		if (l.getProveedor() == null || l.getProveedor().getId() == null)
			throw new IllegalArgumentException("Seleccione el proveedor.");

		Producto prod = productoRepo.findById(l.getProducto().getId())
				.orElseThrow(() -> new IllegalArgumentException("El producto no existe."));
		Proveedor prov = proveedorRepo.findById(l.getProveedor().getId())
				.orElseThrow(() -> new IllegalArgumentException("El proveedor no existe."));

		// Evento 4 del CUS05: fecha de vencimiento ya vencida -> no puede recibirse
		if (l.getFechaVencimiento().isBefore(LocalDate.now()))
			throw new IllegalArgumentException(
					"La fecha de vencimiento ya pasó: el lote no puede recibirse (derivar a rechazo/retorno).");
		if (l.getFechaProduccion().isAfter(l.getFechaVencimiento()))
			throw new IllegalArgumentException("La fecha de producción no puede ser posterior a la de vencimiento.");

		// Evento 5 del CUS05: cantidad o unidad distintas a lo declarado -> observacion
		StringBuilder obs = new StringBuilder();
		if (!l.getCantidadRecibida().equals(l.getCantidadDeclarada()))
			obs.append("Discrepancia de cantidad: declarado ").append(l.getCantidadDeclarada())
					.append(", recibido ").append(l.getCantidadRecibida()).append(". ");
		if (!l.getUnidad().trim().equalsIgnoreCase(prod.getUnidadMedida()))
			obs.append("Discrepancia de unidad: declarada ").append(prod.getUnidadMedida())
					.append(", recibida ").append(l.getUnidad().trim()).append(". ");
		if (obs.length() > 0 && !Boolean.TRUE.equals(l.getAceptarConObservacion()))
			throw new IllegalArgumentException(obs
					+ "Marque \"Recibir con observación\" para registrarlo o rechace el lote.");
		if (l.getObservacion() != null && !l.getObservacion().isBlank())
			obs.append(l.getObservacion().trim());

		l.setProducto(prod);
		l.setProveedor(prov);
		l.setObservacion(obs.length() == 0 ? null : obs.toString().trim());
		l.setEstado(EstadoLote.RECIBIDO_PENDIENTE_INSPECCION);
		l.setFechaRecepcion(LocalDateTime.now());
		repo.save(l);
		bitacora.registrar(l, null, EstadoLote.RECIBIDO_PENDIENTE_INSPECCION);
	}

	/**
	 * ATAJO TEMPORAL: pasa el lote a inventario (VIGENTE) mientras no se construyan
	 * CU03/CU04 (inspeccion y conformidad) ni CU08 (registrar en inventario).
	 */
	@Transactional
	public void aprobar(int id) {
		Lote l = repo.findById(id).orElseThrow();
		if (l.getEstado() != EstadoLote.RECIBIDO_PENDIENTE_INSPECCION)
			throw new IllegalStateException("Solo un lote pendiente de inspección puede pasar a inventario.");
		EstadoLote anterior = l.getEstado();
		l.setEstado(EstadoLote.VIGENTE);
		bitacora.registrar(l, anterior, EstadoLote.VIGENTE);
	}

	/** CUS13 (flujo 2): lotes cuya fecha de vencimiento ya se cumplio y que no estan RETIRADOS. */
	@Transactional(readOnly = true)
	public List<LoteDTO> listarVencidos() {
		LocalDate hoy = LocalDate.now();
		return repo.findAll().stream()
				.filter(l -> l.getFechaVencimiento().isBefore(hoy) && l.getEstado() != EstadoLote.RETIRADO)
				.map(this::toDTO).toList();
	}

	/**
	 * CUS13 (flujo 6-7, RF13, RF23): cambia los lotes a VENCIDO, bloquea su despacho y
	 * registra el cambio en la bitacora. Los que ya estaban VENCIDOS no se procesan de nuevo (evento 3).
	 * @return {bloqueados, yaBloqueados}
	 */
	@Transactional
	public int[] bloquear(List<Integer> ids) {
		int bloqueados = 0, yaBloqueados = 0;
		LocalDate hoy = LocalDate.now();
		for (Lote l : repo.findAllById(ids)) {
			if (l.getEstado() == EstadoLote.VENCIDO) {
				yaBloqueados++;
				continue;
			}
			if (!l.getFechaVencimiento().isBefore(hoy) || l.getEstado() == EstadoLote.RETIRADO)
				throw new IllegalStateException("El lote " + l.getNumeroLote() + " no corresponde bloquear.");
			EstadoLote anterior = l.getEstado();
			l.setEstado(EstadoLote.VENCIDO);
			bitacora.registrar(l, anterior, EstadoLote.VENCIDO);
			bloqueados++;
		}
		return new int[] { bloqueados, yaBloqueados };
	}

	/**
	 * Evento 6 del CUS13 (RF13): un lote VENCIDO no puede salir. Aun no existe el modulo de
	 * despachos; este metodo solo aplica la regla de bloqueo.
	 */
	@Transactional(readOnly = true)
	public void despachar(int id) {
		Lote l = repo.findById(id).orElseThrow();
		if (l.getEstado() == EstadoLote.VENCIDO || l.getFechaVencimiento().isBefore(LocalDate.now()))
			throw new IllegalStateException("Despacho bloqueado: el lote " + l.getNumeroLote()
					+ " está vencido y no puede salir del almacén.");
		if (l.getEstado() != EstadoLote.VIGENTE && l.getEstado() != EstadoLote.POR_VENCER)
			throw new IllegalStateException("El lote " + l.getNumeroLote() + " no está disponible para despacho.");
	}

	/** RF06: vida util restante = fecha de vencimiento - fecha actual (en dias). */
	public static long diasRestantes(Lote l) {
		return ChronoUnit.DAYS.between(LocalDate.now(), l.getFechaVencimiento());
	}

	LoteDTO toDTO(Lote l) {
		LoteDTO d = new LoteDTO();
		d.setId(l.getId());
		d.setNumeroLote(l.getNumeroLote());
		d.setProducto(l.getProducto().getNombre());
		d.setProveedor(l.getProveedor().getRazonSocial());
		d.setGuiaRemision(l.getGuiaRemision());
		d.setCantidadRecibida(l.getCantidadRecibida());
		d.setUnidad(l.getUnidad());
		d.setFechaVencimiento(l.getFechaVencimiento());
		d.setDiasRestantes(diasRestantes(l));
		d.setEstado(l.getEstado().name());
		d.setObservacion(l.getObservacion());
		return d;
	}

}