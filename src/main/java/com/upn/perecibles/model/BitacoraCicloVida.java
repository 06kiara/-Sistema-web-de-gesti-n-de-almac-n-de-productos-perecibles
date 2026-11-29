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
@Table(name = "bitacora_ciclo_vida")
public class BitacoraCicloVida {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@ManyToOne(optional = false)
	@JoinColumn(name = "lote_id")
	private Lote lote;

	@Column(name = "estado_anterior", length = 40)
	private String estadoAnterior;

	@Column(name = "estado_nuevo", nullable = false, length = 40)
	private String estadoNuevo;

	@Column(name = "fecha_hora", nullable = false)
	private LocalDateTime fechaHora;

	@Column(nullable = false, length = 60)
	private String usuario;

	public BitacoraCicloVida() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public Lote getLote() { return lote; }
	public void setLote(Lote lote) { this.lote = lote; }

	public String getEstadoAnterior() { return estadoAnterior; }
	public void setEstadoAnterior(String estadoAnterior) { this.estadoAnterior = estadoAnterior; }

	public String getEstadoNuevo() { return estadoNuevo; }
	public void setEstadoNuevo(String estadoNuevo) { this.estadoNuevo = estadoNuevo; }

	public LocalDateTime getFechaHora() { return fechaHora; }
	public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }

	public String getUsuario() { return usuario; }
	public void setUsuario(String usuario) { this.usuario = usuario; }

}
