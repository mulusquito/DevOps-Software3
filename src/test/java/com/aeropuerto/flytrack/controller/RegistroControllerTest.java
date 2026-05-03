package com.aeropuerto.flytrack.controller;

import com.aeropuerto.flytrack.config.WebMvcGlobalModelAdvice;
import com.aeropuerto.flytrack.repository.PasajeroRepository;
import com.aeropuerto.flytrack.service.PasajeroService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@WebMvcTest(controllers = RegistroController.class, excludeAutoConfiguration = SecurityAutoConfiguration.class)
@Import(WebMvcGlobalModelAdvice.class)
class RegistroControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PasajeroService pasajeroService;

    @MockBean
    private PasajeroRepository pasajeroRepository;

    @Test
    void registro_get_ok() throws Exception {
        mockMvc.perform(get("/registro"))
                .andExpect(status().isOk())
                .andExpect(view().name("registro"));
    }
}
