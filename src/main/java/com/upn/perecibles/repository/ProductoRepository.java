package com.upn.perecibles.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.upn.perecibles.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {

}
