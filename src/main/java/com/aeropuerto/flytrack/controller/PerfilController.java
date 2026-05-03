package com.aeropuerto.flytrack.controller;

import com.aeropuerto.flytrack.dto.PerfilForm;
import com.aeropuerto.flytrack.entity.Pasajero;
import com.aeropuerto.flytrack.repository.PasajeroRepository;
import com.aeropuerto.flytrack.service.PasajeroService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Pantalla de configuración para editar datos del perfil del pasajero autenticado.
 */
@Controller
public class PerfilController {

    private final PasajeroRepository pasajeroRepository;
    private final PasajeroService pasajeroService;

    public PerfilController(PasajeroRepository pasajeroRepository, PasajeroService pasajeroService) {
        this.pasajeroRepository = pasajeroRepository;
        this.pasajeroService = pasajeroService;
    }

    @GetMapping("/configuraciones")
    public String mostrar(
            Model model,
            @ModelAttribute("perfil") PerfilForm perfil,
            @AuthenticationPrincipal UserDetails usuario,
            @RequestParam(value = "guardado", required = false) String guardado
    ) {
        Pasajero p = pasajeroRepository.findByEmailIgnoreCase(usuario.getUsername())
                .orElseThrow(() -> new IllegalStateException("Cuenta no encontrada."));
        perfil.setNombreCompleto(p.getNombreCompleto());
        perfil.setDocumentoIdentidad(p.getDocumentoIdentidad());
        perfil.setTelefono(p.getTelefono());
        perfil.setNacionalidad(p.getNacionalidad());
        perfil.setCiudadResidencia(p.getCiudadResidencia());
        perfil.setPasswordActual(null);
        perfil.setNuevaPassword(null);
        perfil.setConfirmarNuevaPassword(null);
        model.addAttribute("perfilGuardado", "1".equals(guardado));
        return "configuraciones";
    }

    @PostMapping("/configuraciones")
    public String guardar(
            @Valid @ModelAttribute("perfil") PerfilForm perfil,
            BindingResult bindingResult,
            @AuthenticationPrincipal UserDetails usuario
    ) {
        if (bindingResult.hasErrors()) {
            return "configuraciones";
        }
        try {
            pasajeroService.actualizarPerfil(usuario.getUsername(), perfil, bindingResult);
        } catch (IllegalStateException ex) {
            bindingResult.reject("perfilError", ex.getMessage());
            return "configuraciones";
        }
        if (bindingResult.hasErrors()) {
            return "configuraciones";
        }
        return "redirect:/configuraciones?guardado=1";
    }
}
