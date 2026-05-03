package com.aeropuerto.flytrack.repository;

import com.aeropuerto.flytrack.entity.ReporteEquipaje;
import org.springframework.data.jpa.repository.JpaRepository;

/** Persistencia de reportes de equipaje y comprobación de unicidad del número de reporte. */
public interface ReporteEquipajeRepository extends JpaRepository<ReporteEquipaje, Long> {
    boolean existsByNumeroReporte(String numeroReporte);
}
