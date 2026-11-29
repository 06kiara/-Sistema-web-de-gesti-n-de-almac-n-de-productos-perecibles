package com.upn.perecibles.dto;

import java.time.LocalDate;

public class AlertaDTO {

	private Integer id;

	private String producto;

	private String numeroLote;

	private Integer cantidad;

	private LocalDate fechaVencimiento;

	private Long diasRestantes;

	private String criticidad;

	private String estado;

	private String accion;

	public AlertaDTO() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getProducto() { return producto; }
	public void setProducto(String producto) { this.producto = producto; }

	public String getNumeroLote() { return numeroLote; }
	public void setNumeroLote(String numeroLote) { this.numeroLote = numeroLote; }

	public Integer getCantidad() { return cantidad; }
	public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }

	public LocalDate getFechaVencimiento() { return fechaVencimiento; }
	public void setFechaVencimiento(LocalDate fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }

	public Long getDiasRestantes() { return diasRestantes; }
	public void setDiasRestantes(Long diasRestantes) { this.diasRestantes = diasRestantes; }

	public String getCriticidad() { return criticidad; }
	public void setCriticidad(String criticidad) { this.criticidad = criticidad; }

	public String getEstado() { return estado; }
	public void setEstado(String estado) { this.estado = estado; }

	public String getAccion() { return accion; }
	public void setAccion(String accion) { this.accion = accion; }

}
