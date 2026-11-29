package com.upn.perecibles.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "lotes")
public class Lote {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@NotBlank
	@Column(name = "numero_lote", nullable = false, length = 40)
	private String numeroLote;

	@ManyToOne(optional = false)
	@JoinColumn(name = "producto_id")
	private Producto producto;

	@ManyToOne(optional = false)
	@JoinColumn(name = "proveedor_id")
	private Proveedor proveedor;

	@NotBlank
	@Column(name = "guia_remision", nullable = false, length = 40)
	private String guiaRemision;

	@NotNull
	@Positive
	@Column(name = "cantidad_declarada", nullable = false)
	private Integer cantidadDeclarada;

	@NotNull
	@Positive
	@Column(name = "cantidad_recibida", nullable = false)
	private Integer cantidadRecibida;

	@NotBlank
	@Column(nullable = false, length = 20)
	private String unidad;

	@NotNull
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	@Column(name = "fecha_produccion", nullable = false)
	private LocalDate fechaProduccion;

	@NotNull
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	@Column(name = "fecha_vencimiento", nullable = false)
	private LocalDate fechaVencimiento;

	@Column(name = "fecha_recepcion")
	private LocalDateTime fechaRecepcion;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 40)
	private EstadoLote estado;

	@Column(length = 255)
	private String observacion;

	@Transient
	private Boolean aceptarConObservacion;

	public Lote() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getNumeroLote() { return numeroLote; }
	public void setNumeroLote(String numeroLote) { this.numeroLote = numeroLote; }

	public Producto getProducto() { return producto; }
	public void setProducto(Producto producto) { this.producto = producto; }

	public Proveedor getProveedor() { return proveedor; }
	public void setProveedor(Proveedor proveedor) { this.proveedor = proveedor; }

	public String getGuiaRemision() { return guiaRemision; }
	public void setGuiaRemision(String guiaRemision) { this.guiaRemision = guiaRemision; }

	public Integer getCantidadDeclarada() { return cantidadDeclarada; }
	public void setCantidadDeclarada(Integer cantidadDeclarada) { this.cantidadDeclarada = cantidadDeclarada; }

	public Integer getCantidadRecibida() { return cantidadRecibida; }
	public void setCantidadRecibida(Integer cantidadRecibida) { this.cantidadRecibida = cantidadRecibida; }

	public String getUnidad() { return unidad; }
	public void setUnidad(String unidad) { this.unidad = unidad; }

	public LocalDate getFechaProduccion() { return fechaProduccion; }
	public void setFechaProduccion(LocalDate fechaProduccion) { this.fechaProduccion = fechaProduccion; }

	public LocalDate getFechaVencimiento() { return fechaVencimiento; }
	public void setFechaVencimiento(LocalDate fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }

	public LocalDateTime getFechaRecepcion() { return fechaRecepcion; }
	public void setFechaRecepcion(LocalDateTime fechaRecepcion) { this.fechaRecepcion = fechaRecepcion; }

	public EstadoLote getEstado() { return estado; }
	public void setEstado(EstadoLote estado) { this.estado = estado; }

	public String getObservacion() { return observacion; }
	public void setObservacion(String observacion) { this.observacion = observacion; }

	public Boolean getAceptarConObservacion() { return aceptarConObservacion; }
	public void setAceptarConObservacion(Boolean aceptarConObservacion) { this.aceptarConObservacion = aceptarConObservacion; }

}
