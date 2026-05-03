package com.aeropuerto.flytrack.dto;

/**
 * Puerta de embarque efectiva o mensaje cuando no aplica (p. ej. vuelo cancelado).
 *
 * @param mensaje texto para el usuario
 * @param puerta   código de puerta; puede ser {@code null} si el vuelo está cancelado
 */
public record PuertaResponse(String mensaje, String puerta) {}
