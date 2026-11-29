package com.upn.perecibles.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.upn.perecibles.model.Alerta;

public interface AlertaRepository extends JpaRepository<Alerta, Integer> {

	List<Alerta> findAllByOrderByFechaGeneracionDesc();

}
