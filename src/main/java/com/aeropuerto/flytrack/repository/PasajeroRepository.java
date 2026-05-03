package com.aeropuerto.flytrack.repository;

import com.aeropuerto.flytrack.entity.Pasajero;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/** Acceso a pasajeros registrados (login por correo). */
public interface PasajeroRepository extends JpaRepository<Pasajero, Long> {

    Optional<Pasajero> findByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCase(String email);
}
