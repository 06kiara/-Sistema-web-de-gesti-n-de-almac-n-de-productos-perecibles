package com.upn.perecibles.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.upn.perecibles.dto.ProductoDTO;
import com.upn.perecibles.model.Producto;
import com.upn.perecibles.repository.ProductoRepository;

@Service
public class ProductoService {

	@Autowired
	private ProductoRepository repo;

	public List<ProductoDTO> listar() {
		return repo.findAll().stream().map(this::toDTO).toList();
	}

	public void saveProducto(Producto p) {
		repo.save(p);
	}

	public Producto getProducto(int id) {
		return repo.findById(id).orElseThrow();
	}

	public void deleteProducto(int id) {
		repo.deleteById(id);
	}

	private ProductoDTO toDTO(Producto p) {
		ProductoDTO d = new ProductoDTO();
		d.setId(p.getId());
		d.setNombre(p.getNombre());
		d.setCategoria(p.getCategoria());
		d.setUnidadMedida(p.getUnidadMedida());
		d.setUmbralDias(p.getUmbralDias());
		return d;
	}

}
