package com.aeropuerto.flytrack.config;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/**
 * Añade el token CSRF al modelo en las vistas {@link Controller} (login, registro, panel).
 */
@ControllerAdvice(annotations = Controller.class)
public class WebMvcGlobalModelAdvice {

    @ModelAttribute
    public void exposeCsrf(HttpServletRequest request, Model model) {        Object attr = request.getAttribute(CsrfToken.class.getName());
        if (attr instanceof CsrfToken token) {
            model.addAttribute("csrfToken", token);
        }
    }
}
