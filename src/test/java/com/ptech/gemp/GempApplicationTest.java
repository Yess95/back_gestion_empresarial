package com.ptech.gemp;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Test básico para verificar que el contexto de Spring Boot se carga correctamente
 */
@SpringBootTest
@AutoConfigureMockMvc  // Para compartir el mismo contexto con otros tests
@ActiveProfiles("test")
class GempApplicationTest {

    @Test
    void contextLoads() {
        // Este test verifica que el contexto de Spring Boot se carga correctamente
        // con la configuración de test (H2, JWT, etc.)
    }
}
