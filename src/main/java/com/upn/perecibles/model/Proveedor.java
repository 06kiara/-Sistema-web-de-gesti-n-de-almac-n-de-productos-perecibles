package com.upn.perecibles.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "proveedores")
public class Proveedor {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@NotBlank
	@Column(name = "razon_social", nullable = false, length = 120)
	private String razonSocial;

	@NotBlank
	@Pattern(regexp = "\\d{11}", message = "El RUC debe tener 11 digitos")
	@Column(nullable = false, length = 11, unique = true)
	private String ruc;

	@Column(length = 20)
	private String telefono;

	public Proveedor() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getRazonSocial() { return razonSocial; }
	public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }

	public String getRuc() { return ruc; }
	public void setRuc(String ruc) { this.ruc = ruc; }

	public String getTelefono() { return telefono; }
	public void setTelefono(String telefono) { this.telefono = telefono; }

}
