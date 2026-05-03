package com.aeropuerto.flytrack.service;

import com.aeropuerto.flytrack.dto.PerfilForm;
import com.aeropuerto.flytrack.dto.RegistroForm;
import com.aeropuerto.flytrack.entity.Pasajero;
import com.aeropuerto.flytrack.repository.PasajeroRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
/**
 * Alta y actualización de datos de pasajeros.
 */
@Service
public class PasajeroService {
    private final PasajeroRepository pasajeroRepository;
    private final PasswordEncoder passwordEncoder;

    public PasajeroService(PasajeroRepository pasajeroRepository, PasswordEncoder passwordEncoder) {
        this.pasajeroRepository = pasajeroRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void registrar(RegistroForm form) {
        if (pasajeroRepository.existsByEmailIgnoreCase(form.getEmail().trim())) {
            throw new IllegalStateException("Ya existe una cuenta con este correo electrónico.");
        }
        Pasajero p = new Pasajero();
        p.setNombreCompleto(form.getNombreCompleto().trim());
        p.setDocumentoIdentidad(form.getDocumentoIdentidad().trim());
        p.setEmail(form.getEmail().trim().toLowerCase());
        p.setTelefono(form.getTelefono().trim().replaceAll("\\s+", " "));
        p.setNacionalidad(StringUtils.hasText(form.getNacionalidad()) ? form.getNacionalidad().trim() : null);
        p.setCiudadResidencia(StringUtils.hasText(form.getCiudadResidencia()) ? form.getCiudadResidencia().trim() : null);
        p.setPasswordHash(passwordEncoder.encode(form.getPassword()));
        try {
            pasajeroRepository.save(p);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalStateException("No se pudo completar el registro. Intente con otro correo.", e);
        }
    }

    /**
     * Actualiza nombre, documento, teléfono, nacionalidad y ciudad. Si indica nueva contraseña,
     * valida la actual y la confirmación.
     */
    @Transactional
    public void actualizarPerfil(String emailLogin, PerfilForm form, BindingResult bindingResult) {
        Pasajero p = pasajeroRepository.findByEmailIgnoreCase(emailLogin)
                .orElseThrow(() -> new IllegalStateException("No se encontró su cuenta."));

        p.setNombreCompleto(form.getNombreCompleto().trim());
        p.setDocumentoIdentidad(form.getDocumentoIdentidad().trim());
        p.setTelefono(form.getTelefono().trim().replaceAll("\\s+", " "));
        p.setNacionalidad(StringUtils.hasText(form.getNacionalidad()) ? form.getNacionalidad().trim() : null);
        p.setCiudadResidencia(StringUtils.hasText(form.getCiudadResidencia()) ? form.getCiudadResidencia().trim() : null);

        boolean quiereCambiar = StringUtils.hasText(form.getNuevaPassword())
                || StringUtils.hasText(form.getConfirmarNuevaPassword())
                || StringUtils.hasText(form.getPasswordActual());

        if (quiereCambiar) {
            if (!StringUtils.hasText(form.getPasswordActual())) {
                bindingResult.rejectValue("passwordActual", "required", "Indique su contraseña actual para cambiarla.");
                return;
            }
            if (!passwordEncoder.matches(form.getPasswordActual(), p.getPasswordHash())) {
                bindingResult.rejectValue("passwordActual", "invalid", "La contraseña actual no es correcta.");
                return;
            }
            if (!StringUtils.hasText(form.getNuevaPassword()) || form.getNuevaPassword().length() < 6) {
                bindingResult.rejectValue("nuevaPassword", "invalid", "La nueva contraseña debe tener al menos 6 caracteres.");
                return;
            }
            if (!form.getNuevaPassword().equals(form.getConfirmarNuevaPassword())) {
                bindingResult.rejectValue("confirmarNuevaPassword", "mismatch", "Las nuevas contraseñas no coinciden.");
                return;
            }
            p.setPasswordHash(passwordEncoder.encode(form.getNuevaPassword()));
        }

        pasajeroRepository.save(p);
    }
}