package com.upn.perecibles.dto;


public class ProveedorDTO {

	private Integer id;

	private String razonSocial;

	private String ruc;

	private String telefono;

	public ProveedorDTO() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getRazonSocial() { return razonSocial; }
	public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }

	public String getRuc() { return ruc; }
	public void setRuc(String ruc) { this.ruc = ruc; }

	public String getTelefono() { return telefono; }
	public void setTelefono(String telefono) { this.telefono = telefono; }

}
