package com.aeropuerto.flytrack.dto;

/**
 * Mensaje textual para el pasajero sobre cambios o ausencia de cambios en el vuelo.
 *
 * @param mensaje texto listo para mostrar en pantalla
 */
public record NotificacionResponse(String mensaje) {}
