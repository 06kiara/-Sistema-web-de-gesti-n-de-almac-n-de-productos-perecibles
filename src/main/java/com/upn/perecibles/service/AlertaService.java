package com.upn.perecibles.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.upn.perecibles.dto.AlertaDTO;
import com.upn.perecibles.model.Alerta;
import com.upn.perecibles.model.EstadoLote;
import com.upn.perecibles.model.Lote;
import com.upn.perecibles.repository.AlertaRepository;
import com.upn.perecibles.repository.LoteRepository;

@Service
public class AlertaService {

	public static final String PENDIENTE = "PENDIENTE";
	public static final String ATENDIDA = "ATENDIDA";

	@Autowired
	private AlertaRepository repo;
	@Autowired
	private LoteRepository loteRepo;
	@Autowired
	private BitacoraService bitacora;

	/**
	 * CUS11 (flujo principal 2-5): compara la vida util restante con el umbral del producto
	 * (RF22), cambia el lote a POR_VENCER y genera la alerta (RF12) con su criticidad.
	 * El paso a VENCIDO NO se hace aqui: es del CUS13.
	 * @return cantidad de alertas generadas
	 */
	@Transactional
	public int generar() {
		int generadas = 0;
		for (Lote l : loteRepo.findByEstado(EstadoLote.VIGENTE)) {
			long dias = LoteService.diasRestantes(l);
			int umbral = l.getProducto().getUmbralDias();
			if (dias >= 0 && dias <= umbral) {
				l.setEstado(EstadoLote.POR_VENCER);
				Alerta a = new Alerta();
				a.setLote(l);
				a.setFechaGeneracion(LocalDateTime.now());
				a.setCriticidad(criticidad(dias, umbral));
				a.setEstado(PENDIENTE);
				repo.save(a);
				bitacora.registrar(l, EstadoLote.VIGENTE, EstadoLote.POR_VENCER);
				generadas++;
			}
		}
		return generadas;
	}

	/** Tercio inferior del umbral = ALTA, tercio medio = MEDIA, resto = BAJA. */
	static String criticidad(long dias, int umbral) {
		if (dias * 3 <= umbral) return "ALTA";
		if (dias * 3 <= umbral * 2L) return "MEDIA";
		return "BAJA";
	}

	/**
	 * CORREGIDO: Filtro a prueba de balas.
	 * Si el estado es "TODOS" o nulo, muestra todo.
	 * Si el estado es "PENDIENTE" o "ATENDIDA", filtra por ese valor exacto.
	 */
	@Transactional(readOnly = true)
	public List<AlertaDTO> listar(String estado, String criticidad) {
		return repo.findAllByOrderByFechaGeneracionDesc().stream()
				.filter(a -> {
					if (estado == null || estado.isBlank() || estado.equalsIgnoreCase("TODOS")) return true;
					return a.getEstado().trim().equalsIgnoreCase(estado.trim());
				})
				.filter(a -> {
					if (criticidad == null || criticidad.isBlank() || criticidad.equalsIgnoreCase("TODAS")) return true;
					return a.getCriticidad().trim().equalsIgnoreCase(criticidad.trim());
				})
				.map(this::toDTO).toList();
	}

	@Transactional(readOnly = true)
	public AlertaDTO getAlerta(int id) {
		return toDTO(repo.findById(id).orElseThrow());
	}

	/** CUS11 (flujo principal 7-8, RF09): registrar la accion y marcar la alerta como ATENDIDA. */
	@Transactional
	public void atender(int id, String accion) {
		Alerta a = repo.findById(id).orElseThrow();
		if (ATENDIDA.equals(a.getEstado()))
			throw new IllegalStateException("La alerta ya fue atendida.");
		if (accion == null || accion.isBlank())
			throw new IllegalArgumentException("Registre la acción a tomar.");
		a.setAccion(accion.trim());
		a.setEstado(ATENDIDA);
		a.setFechaAtencion(LocalDateTime.now());
		a.setUsuarioAtencion(BitacoraService.USUARIO_DEMO);
	}

	private AlertaDTO toDTO(Alerta a) {
		AlertaDTO d = new AlertaDTO();
		d.setId(a.getId());
		d.setProducto(a.getLote().getProducto().getNombre());
		d.setNumeroLote(a.getLote().getNumeroLote());
		d.setCantidad(a.getLote().getCantidadRecibida());
		d.setFechaVencimiento(a.getLote().getFechaVencimiento());
		d.setDiasRestantes(LoteService.diasRestantes(a.getLote()));
		d.setCriticidad(a.getCriticidad());
		d.setEstado(a.getEstado());
		d.setAccion(a.getAccion());
		return d;
	}

}