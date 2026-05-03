package com.aeropuerto.flytrack.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Cuerpo JSON para crear un reporte de inconveniente con equipaje.
 *
 * @param numeroVuelo    número de vuelo (debe existir en el sistema)
 * @param numeroEquipaje etiqueta de equipaje registrada para ese vuelo
 * @param descripcion    texto libre del problema
 */
public record ReporteCreateRequest(
        @NotBlank(message = "El número de vuelo es obligatorio.")
        String numeroVuelo,

        @NotBlank(message = "El número de equipaje es obligatorio.")
        String numeroEquipaje,

        @NotBlank(message = "La descripción del problema es obligatoria.")
        @Size(max = 2000, message = "La descripción no puede superar los 2000 caracteres.")
        String descripcion
) {}
