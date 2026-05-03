package com.aeropuerto.flytrack.dto;

/**
 * Confirmación de alta de un reporte de equipaje.
 *
 * @param numeroReporte identificador único generado (prefijo REP-)
 * @param mensaje       texto de confirmación para el usuario
 */
public record ReporteCreateResponse(String numeroReporte, String mensaje) {}
