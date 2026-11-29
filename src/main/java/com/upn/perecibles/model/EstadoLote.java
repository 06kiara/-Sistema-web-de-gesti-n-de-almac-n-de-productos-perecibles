package com.upn.perecibles.model;

/** Estados del ciclo de vida de un lote (Informe, entidad "Bitacora de ciclo de vida"). */
public enum EstadoLote {
	RECIBIDO_PENDIENTE_INSPECCION,
	VIGENTE,
	POR_VENCER,
	VENCIDO,
	RETIRADO
}
