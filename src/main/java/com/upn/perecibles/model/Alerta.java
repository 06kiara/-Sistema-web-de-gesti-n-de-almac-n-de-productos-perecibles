package com.upn.perecibles.model;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "alertas")
public class Alerta {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@ManyToOne(optional = false)
	@JoinColumn(name = "lote_id")
	private Lote lote;

	@Column(name = "fecha_generacion", nullable = false)
	private LocalDateTime fechaGeneracion;

	@Column(nullable = false, length = 10)
	private String criticidad;

	@Column(nullable = false, length = 12)
	private String estado;

	@Column(length = 255)
	private String accion;

	@Column(name = "fecha_atencion")
	private LocalDateTime fechaAtencion;

	@Column(name = "usuario_atencion", length = 60)
	private String usuarioAtencion;

	public Alerta() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public Lote getLote() { return lote; }
	public void setLote(Lote lote) { this.lote = lote; }

	public LocalDateTime getFechaGeneracion() { return fechaGeneracion; }
	public void setFechaGeneracion(LocalDateTime fechaGeneracion) { this.fechaGeneracion = fechaGeneracion; }

	public String getCriticidad() { return criticidad; }
	public void setCriticidad(String criticidad) { this.criticidad = criticidad; }

	public String getEstado() { return estado; }
	public void setEstado(String estado) { this.estado = estado; }

	public String getAccion() { return accion; }
	public void setAccion(String accion) { this.accion = accion; }

	public LocalDateTime getFechaAtencion() { return fechaAtencion; }
	public void setFechaAtencion(LocalDateTime fechaAtencion) { this.fechaAtencion = fechaAtencion; }

	public String getUsuarioAtencion() { return usuarioAtencion; }
	public void setUsuarioAtencion(String usuarioAtencion) { this.usuarioAtencion = usuarioAtencion; }

}
