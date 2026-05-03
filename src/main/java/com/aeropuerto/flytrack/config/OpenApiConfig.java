package com.aeropuerto.flytrack.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Metadatos de la documentación OpenAPI (Swagger UI).
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI flyTrackOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("FlyTrack — AeroPuerto Smart")
                        .version("1.0")
                        .description("API para itinerarios, notificaciones, puertas de embarque y reportes de equipaje."));
    }
}
