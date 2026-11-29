package com.upn.perecibles.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.upn.perecibles.model.EstadoLote;
import com.upn.perecibles.model.Lote;

public interface LoteRepository extends JpaRepository<Lote, Integer> {

	List<Lote> findByEstado(EstadoLote estado);

}
