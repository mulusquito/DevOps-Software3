package com.aeropuerto.flytrack.controller;

import com.aeropuerto.flytrack.dto.ReporteCreateRequest;
import com.aeropuerto.flytrack.dto.ReporteCreateResponse;
import com.aeropuerto.flytrack.service.ReporteEquipajeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST para registrar inconvenientes con equipaje facturado.
 */
@RestController
@RequestMapping("/api/reportes")
@Tag(name = "Reportes de equipaje", description = "Alta de reportes vinculados a vuelo y etiqueta registrada")
public class ReporteEquipajeController {

    private final ReporteEquipajeService reporteEquipajeService;

    public ReporteEquipajeController(ReporteEquipajeService reporteEquipajeService) {
        this.reporteEquipajeService = reporteEquipajeService;
    }

    @Operation(summary = "Crear reporte", description = "Genera un número REP- único y guarda el incidente.")
    @PostMapping
    public ReporteCreateResponse crear(@Valid @RequestBody ReporteCreateRequest body) {
        return reporteEquipajeService.crear(body);
    }
}
