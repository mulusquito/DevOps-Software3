package com.aeropuerto.flytrack.security;

import com.aeropuerto.flytrack.entity.Pasajero;
import com.aeropuerto.flytrack.repository.PasajeroRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Carga usuarios para Spring Security a partir del correo (nombre de usuario de inicio de sesión).
 */
@Service
public class PasajeroUserDetailsService implements UserDetailsService {

    private final PasajeroRepository pasajeroRepository;

    public PasajeroUserDetailsService(PasajeroRepository pasajeroRepository) {
        this.pasajeroRepository = pasajeroRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Pasajero p = pasajeroRepository.findByEmailIgnoreCase(username.trim())
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
        return User.builder()
                .username(p.getEmail())
                .password(p.getPasswordHash())
                .roles("PASAJERO")
                .build();
    }
}
