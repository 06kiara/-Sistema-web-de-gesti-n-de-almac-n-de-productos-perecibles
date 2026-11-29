package com.upn.perecibles.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.upn.perecibles.dto.BitacoraDTO;
import com.upn.perecibles.model.BitacoraCicloVida;
import com.upn.perecibles.model.EstadoLote;
import com.upn.perecibles.model.Lote;
import com.upn.perecibles.repository.BitacoraCicloVidaRepository;

/** RF23: registrar en la bitacora cada cambio de estado del lote. */
@Service
public class BitacoraService {

	/** Todavia no hay login: se reemplaza por el usuario autenticado cuando exista (RNF-003). */
	public static final String USUARIO_DEMO = "usuario.demo";

	@Autowired
	private BitacoraCicloVidaRepository repo;

	public void registrar(Lote lote, EstadoLote anterior, EstadoLote nuevo) {
		BitacoraCicloVida b = new BitacoraCicloVida();
		b.setLote(lote);
		b.setEstadoAnterior(anterior == null ? null : anterior.name());
		b.setEstadoNuevo(nuevo.name());
		b.setFechaHora(LocalDateTime.now());
		b.setUsuario(USUARIO_DEMO);
		repo.save(b);
	}

	@Transactional(readOnly = true)
	public List<BitacoraDTO> listar() {
		return repo.findAllByOrderByIdDesc().stream().map(b -> {
			BitacoraDTO d = new BitacoraDTO();
			d.setId(b.getId());
			d.setNumeroLote(b.getLote().getNumeroLote());
			d.setEstadoAnterior(b.getEstadoAnterior());
			d.setEstadoNuevo(b.getEstadoNuevo());
			d.setFechaHora(b.getFechaHora());
			d.setUsuario(b.getUsuario());
			return d;
		}).toList();
	}

}
