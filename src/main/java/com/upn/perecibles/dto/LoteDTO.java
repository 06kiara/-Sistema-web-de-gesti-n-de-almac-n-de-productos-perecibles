package com.upn.perecibles.dto;

import java.time.LocalDate;

public class LoteDTO {

	private Integer id;

	private String numeroLote;

	private String producto;

	private String proveedor;

	private String guiaRemision;

	private Integer cantidadRecibida;

	private String unidad;

	private LocalDate fechaVencimiento;

	private Long diasRestantes;

	private String estado;

	private String observacion;

	public LoteDTO() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getNumeroLote() { return numeroLote; }
	public void setNumeroLote(String numeroLote) { this.numeroLote = numeroLote; }

	public String getProducto() { return producto; }
	public void setProducto(String producto) { this.producto = producto; }

	public String getProveedor() { return proveedor; }
	public void setProveedor(String proveedor) { this.proveedor = proveedor; }

	public String getGuiaRemision() { return guiaRemision; }
	public void setGuiaRemision(String guiaRemision) { this.guiaRemision = guiaRemision; }

	public Integer getCantidadRecibida() { return cantidadRecibida; }
	public void setCantidadRecibida(Integer cantidadRecibida) { this.cantidadRecibida = cantidadRecibida; }

	public String getUnidad() { return unidad; }
	public void setUnidad(String unidad) { this.unidad = unidad; }

	public LocalDate getFechaVencimiento() { return fechaVencimiento; }
	public void setFechaVencimiento(LocalDate fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }

	public Long getDiasRestantes() { return diasRestantes; }
	public void setDiasRestantes(Long diasRestantes) { this.diasRestantes = diasRestantes; }

	public String getEstado() { return estado; }
	public void setEstado(String estado) { this.estado = estado; }

	public String getObservacion() { return observacion; }
	public void setObservacion(String observacion) { this.observacion = observacion; }

}
