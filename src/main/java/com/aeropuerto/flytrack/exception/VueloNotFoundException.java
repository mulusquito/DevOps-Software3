package com.aeropuerto.flytrack.exception;

/**
 * Se lanza cuando no existe un vuelo con el número indicado (respuesta HTTP 404).
 */
public class VueloNotFoundException extends RuntimeException {

    public VueloNotFoundException(String numeroVuelo) {
        super("No encontramos el vuelo " + numeroVuelo + ". Verifique el número e intente de nuevo.");
    }
}
