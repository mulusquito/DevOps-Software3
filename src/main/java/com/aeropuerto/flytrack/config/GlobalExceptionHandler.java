package com.aeropuerto.flytrack.config;

import com.aeropuerto.flytrack.exception.EquipajeNoRegistradoException;
import com.aeropuerto.flytrack.exception.VueloNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.stream.Collectors;

/**
 * Respuestas JSON homogéneas para errores de API (validación, vuelo inexistente, equipaje no registrado).
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(VueloNotFoundException.class)
    public ResponseEntity<Map<String, String>> vueloNoEncontrado(VueloNotFoundException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(EquipajeNoRegistradoException.class)
    public ResponseEntity<Map<String, String>> equipajeNoRegistrado(EquipajeNoRegistradoException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", ex.getMessage()));
    }

    /**
     * Errores de Bean Validation ({@code @Valid}) en cuerpos JSON.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> validacion(MethodArgumentNotValidException ex) {
        String detalle = ex.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining(" "));
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", detalle.isBlank() ? "Datos de entrada no válidos." : detalle));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> badRequest(IllegalArgumentException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", ex.getMessage()));
    }
}
