package com.aeropuerto.flytrack.controller;

import com.aeropuerto.flytrack.config.GlobalExceptionHandler;
import com.aeropuerto.flytrack.dto.ReporteCreateResponse;
import com.aeropuerto.flytrack.service.ReporteEquipajeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = ReporteEquipajeController.class, excludeAutoConfiguration = SecurityAutoConfiguration.class)
@Import(GlobalExceptionHandler.class)
class ReporteEquipajeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ReporteEquipajeService reporteEquipajeService;

    @Test
    void crear_cuerpoInvalido_400() throws Exception {
        mockMvc.perform(post("/api/reportes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    void crear_ok() throws Exception {
        when(reporteEquipajeService.crear(any())).thenReturn(
                new ReporteCreateResponse("REP-12345", "Reporte #REP-12345 registrado con éxito"));

        mockMvc.perform(post("/api/reportes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"numeroVuelo\":\"AV456\",\"numeroEquipaje\":\"EQ-45601\",\"descripcion\":\"Test\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.numeroReporte").value("REP-12345"));
    }
}
