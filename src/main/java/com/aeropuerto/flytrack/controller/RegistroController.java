package com.aeropuerto.flytrack.controller;

import com.aeropuerto.flytrack.dto.RegistroForm;
import com.aeropuerto.flytrack.repository.PasajeroRepository;
import com.aeropuerto.flytrack.service.PasajeroService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Formulario público de registro de pasajeros.
 */
@Controller
public class RegistroController {

    private final PasajeroService pasajeroService;
    private final PasajeroRepository pasajeroRepository;

    public RegistroController(PasajeroService pasajeroService, PasajeroRepository pasajeroRepository) {
        this.pasajeroService = pasajeroService;
        this.pasajeroRepository = pasajeroRepository;
    }

    @GetMapping("/registro")
    public String mostrarFormulario(@ModelAttribute("registro") RegistroForm registro) {
        return "registro";
    }

    @PostMapping("/registro")
    public String registrar(
            @Valid @ModelAttribute("registro") RegistroForm registro,
            BindingResult bindingResult
    ) {
        if (bindingResult.hasErrors()) {
            return "registro";
        }
        if (pasajeroRepository.existsByEmailIgnoreCase(registro.getEmail().trim())) {
            bindingResult.rejectValue(
                    "email",
                    "email.duplicate",
                    "Este correo electrónico ya está registrado. Utilice otro o inicie sesión."
            );
            return "registro";
        }
        try {
            pasajeroService.registrar(registro);
        } catch (IllegalStateException ex) {
            String msg = ex.getMessage();
            if (msg != null && msg.toLowerCase().contains("correo")) {
                bindingResult.rejectValue("email", "email.duplicate", msg);
            } else {
                bindingResult.reject("registroError", msg != null ? msg : "No se pudo completar el registro.");
            }
            return "registro";
        }
        return "redirect:/login?registrado";
    }
}
