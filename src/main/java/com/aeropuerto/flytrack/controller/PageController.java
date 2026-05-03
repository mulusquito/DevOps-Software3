package com.aeropuerto.flytrack.controller;

import com.aeropuerto.flytrack.repository.PasajeroRepository;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Páginas HTML: bienvenida, inicio de sesión y panel de pasajero autenticado.
 */
@Controller
public class PageController {

    private final PasajeroRepository pasajeroRepository;

    public PageController(PasajeroRepository pasajeroRepository) {
        this.pasajeroRepository = pasajeroRepository;
    }

    @GetMapping("/")
    public String bienvenida() {
        return "welcome";
    }

    @GetMapping("/dashboard")
    public String panel(Model model, @AuthenticationPrincipal UserDetails usuario) {
        String nombre = pasajeroRepository.findByEmailIgnoreCase(usuario.getUsername())
                .map(p -> p.getNombreCompleto())
                .orElse(usuario.getUsername());
        model.addAttribute("nombrePasajero", nombre);
        return "dashboard";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
