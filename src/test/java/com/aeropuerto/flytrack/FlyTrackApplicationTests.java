package com.aeropuerto.flytrack;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Comprueba que el contexto de Spring arranca con el perfil {@code test} (H2 en memoria).
 */
@SpringBootTest
@ActiveProfiles("test")
class FlyTrackApplicationTests {

    @Test
    void contextLoads() {
    }
}
