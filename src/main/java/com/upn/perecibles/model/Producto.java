package com.upn.perecibles.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "productos")
public class Producto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@NotBlank
	@Column(nullable = false, length = 100)
	private String nombre;

	@Column(length = 60)
	private String categoria;

	@NotBlank
	@Column(name = "unidad_medida", nullable = false, length = 20)
	private String unidadMedida;

	@NotNull
	@Min(1)
	@Column(name = "umbral_dias", nullable = false)
	private Integer umbralDias;

	public Producto() { }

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
