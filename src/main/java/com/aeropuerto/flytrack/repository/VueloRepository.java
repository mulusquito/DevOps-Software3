package com.aeropuerto.flytrack.repository;

import com.aeropuerto.flytrack.entity.Vuelo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/** Acceso JPA a vuelos; búsqueda por número de vuelo sin distinguir mayúsculas. */
public interface VueloRepository extends JpaRepository<Vuelo, Long> {
    Optional<Vuelo> findByNumeroVueloIgnoreCase(String numeroVuelo);
}
