package com.aeropuerto.flytrack.dto;

import java.time.LocalDateTime;

/**
 * Respuesta del itinerario mostrado al pasajero (destino, hora efectiva, puerta original, estado).
 *
 * @param numeroVuelo     código del vuelo
 * @param destino         ciudad o aeropuerto de destino
 * @param horaSalida      hora mostrada (reprogramada si hay {@code nuevoHorario} en entidad)
 * @param puertaEmbarque  puerta original del itinerario
 * @param estado          estado operativo del vuelo
 */
public record ItinerarioResponse(
        String numeroVuelo,
        String destino,
        LocalDateTime horaSalida,
        String puertaEmbarque,
        String estado
) {}
