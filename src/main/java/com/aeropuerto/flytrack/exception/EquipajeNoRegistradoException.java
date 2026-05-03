package com.aeropuerto.flytrack.exception;

/**
 * La etiqueta de equipaje no figura como registrada para el vuelo indicado (respuesta HTTP 400).
 */
public class EquipajeNoRegistradoException extends RuntimeException {

    public EquipajeNoRegistradoException(String numeroVuelo, String numeroEquipaje) {
        super("El equipaje " + numeroEquipaje + " no está registrado en el sistema para el vuelo "
                + numeroVuelo + ". Verifique el número de etiqueta.");
    }
}
