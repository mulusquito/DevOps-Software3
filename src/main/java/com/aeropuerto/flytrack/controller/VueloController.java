package com.aeropuerto.flytrack.controller;

import com.aeropuerto.flytrack.dto.ItinerarioResponse;
import com.aeropuerto.flytrack.dto.NotificacionResponse;
import com.aeropuerto.flytrack.dto.PuertaResponse;
import com.aeropuerto.flytrack.service.VueloService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de consulta de vuelos para pasajeros.
 */
@RestController
@RequestMapping("/api/vuelos")
@Tag(name = "Vuelos", description = "Itinerario, notificaciones y puerta de embarque")
public class VueloController {

    private final VueloService vueloService;

    public VueloController(VueloService vueloService) {
        this.vueloService = vueloService;
    }

    @Operation(summary = "Consultar itinerario", description = "Destino, hora, puerta original y estado del vuelo.")
    @GetMapping("/{numeroVuelo}")
    public ItinerarioResponse itinerario(@PathVariable String numeroVuelo) {
        return vueloService.obtenerItinerario(numeroVuelo);
    }

    @Operation(summary = "Notificación de cambios", description = "Mensaje sobre retrasos, cancelación o cambio de puerta.")
    @GetMapping("/{numeroVuelo}/notificacion")
    public NotificacionResponse notificacion(@PathVariable String numeroVuelo) {
        return vueloService.obtenerNotificacion(numeroVuelo);
    }

    @Operation(summary = "Puerta de embarque", description = "Puerta vigente o mensaje si el vuelo está cancelado.")
    @GetMapping("/{numeroVuelo}/puerta")
    public PuertaResponse puerta(@PathVariable String numeroVuelo) {
        return vueloService.obtenerPuerta(numeroVuelo);
    }
}
