package com.upn.perecibles.dto;


public class ProductoDTO {

	private Integer id;

	private String nombre;

	private String categoria;

	private String unidadMedida;

	private Integer umbralDias;

	public ProductoDTO() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getNombre() { return nombre; }
	public void setNombre(String nombre) { this.nombre = nombre; }

	public String getCategoria() { return categoria; }
	public void setCategoria(String categoria) { this.categoria = categoria; }

	public String getUnidadMedida() { return unidadMedida; }
	public void setUnidadMedida(String unidadMedida) { this.unidadMedida = unidadMedida; }

	public Integer getUmbralDias() { return umbralDias; }
	public void setUmbralDias(Integer umbralDias) { this.umbralDias = umbralDias; }

}
