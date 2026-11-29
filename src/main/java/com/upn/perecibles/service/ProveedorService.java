package com.upn.perecibles.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.upn.perecibles.dto.ProveedorDTO;
import com.upn.perecibles.model.Proveedor;
import com.upn.perecibles.repository.ProveedorRepository;

@Service
public class ProveedorService {

	@Autowired
	private ProveedorRepository repo;

	public List<ProveedorDTO> listar() {
		return repo.findAll().stream().map(this::toDTO).toList();
	}

	public void saveProveedor(Proveedor p) {
		repo.save(p);
	}

	public Proveedor getProveedor(int id) {
		return repo.findById(id).orElseThrow();
	}

	public void deleteProveedor(int id) {
		repo.deleteById(id);
	}

	private ProveedorDTO toDTO(Proveedor p) {
		ProveedorDTO d = new ProveedorDTO();
		d.setId(p.getId());
		d.setRazonSocial(p.getRazonSocial());
		d.setRuc(p.getRuc());
		d.setTelefono(p.getTelefono());
		return d;
	}

}
