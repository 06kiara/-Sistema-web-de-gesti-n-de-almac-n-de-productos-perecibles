package com.upn.perecibles.dto;

import java.time.LocalDateTime;

public class BitacoraDTO {

	private Integer id;

	private String numeroLote;

	private String estadoAnterior;

	private String estadoNuevo;

	private LocalDateTime fechaHora;

	private String usuario;

	public BitacoraDTO() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getNumeroLote() { return numeroLote; }
	public void setNumeroLote(String numeroLote) { this.numeroLote = numeroLote; }

	public String getEstadoAnterior() { return estadoAnterior; }
	public void setEstadoAnterior(String estadoAnterior) { this.estadoAnterior = estadoAnterior; }

	public String getEstadoNuevo() { return estadoNuevo; }
	public void setEstadoNuevo(String estadoNuevo) { this.estadoNuevo = estadoNuevo; }

	public LocalDateTime getFechaHora() { return fechaHora; }
	public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }

	public String getUsuario() { return usuario; }
	public void setUsuario(String usuario) { this.usuario = usuario; }

}
