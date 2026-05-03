package com.aeropuerto.flytrack.controller;

import com.aeropuerto.flytrack.config.GlobalExceptionHandler;
import com.aeropuerto.flytrack.dto.ItinerarioResponse;
import com.aeropuerto.flytrack.exception.VueloNotFoundException;
import com.aeropuerto.flytrack.service.VueloService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = VueloController.class, excludeAutoConfiguration = SecurityAutoConfiguration.class)
@Import(GlobalExceptionHandler.class)
class VueloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private VueloService vueloService;

    @Test
    void itinerario_ok() throws Exception {
        when(vueloService.obtenerItinerario("AV123")).thenReturn(
                new ItinerarioResponse("AV123", "Bogotá", LocalDateTime.of(2025, 5, 15, 14, 30), "B23", "A TIEMPO"));

        mockMvc.perform(get("/api/vuelos/AV123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.destino").value("Bogotá"))
                .andExpect(jsonPath("$.estado").value("A TIEMPO"));
    }

    @Test
    void itinerario_noEncontrado_404() throws Exception {
        when(vueloService.obtenerItinerario("XX")).thenThrow(new VueloNotFoundException("XX"));

        mockMvc.perform(get("/api/vuelos/XX"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").exists());
    }
}
