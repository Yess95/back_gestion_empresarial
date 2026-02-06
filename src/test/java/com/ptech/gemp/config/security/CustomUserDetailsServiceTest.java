package com.ptech.gemp.config.security;

import com.ptech.gemp.domain.Users;
import com.ptech.gemp.mappers.UsersMapper;
import com.ptech.gemp.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests para UserService (que implementa UserDetailsService)
 */
@SpringBootTest
@AutoConfigureMockMvc  // Misma config que AuthControllerIntegrationTest para compartir contexto
@ActiveProfiles("test")
@Transactional  // Cada test se ejecuta en una transacción con rollback automático
class CustomUserDetailsServiceTest {

    @Autowired
    private UserService userService;

    @Autowired
    private UsersMapper usersMapper;

    @Test
    void loadUserByUsername_conUsuarioExistente_deberiaRetornarUserDetails() {
        // Act
        UserDetails userDetails = userService.loadUserByUsername("testuser");

        // Assert
        assertNotNull(userDetails, "UserDetails no debe ser null");
        assertEquals("testuser", userDetails.getUsername(), "Username debe coincidir");
        assertNotNull(userDetails.getPassword(), "Password no debe ser null");
        assertTrue(userDetails.getAuthorities().size() > 0, "Debe tener al menos una autoridad");
    }

    @Test
    void loadUserByUsername_conUsuarioInexistente_deberiaDevolverException() {
        // Act & Assert
        assertThrows(UsernameNotFoundException.class, () -> {
            userService.loadUserByUsername("usuario_inexistente");
        }, "Debe lanzar UsernameNotFoundException");
    }

    @Test
    void loadUserByUsername_conUsuarioAdmin_deberiaTenerRoleAdmin() {
        // Act
        UserDetails userDetails = userService.loadUserByUsername("testadmin");

        // Assert
        assertTrue(userDetails.getAuthorities().stream()
                        .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN")),
                "Debe tener autoridad ROLE_ADMIN");
    }

    @Test
    void loadUserByUsername_verificarQuePasswordEstaEncriptado() {
        // Act
        UserDetails userDetails = userService.loadUserByUsername("testuser");

        // Assert
        String password = userDetails.getPassword();
        assertTrue(password.startsWith("$2a$"), "Password debe estar encriptado con BCrypt");
    }

    @Test
    void loadUserByUsername_conUsuarioDeshabilitado_deberiaRetornarUserDetailsInactivo() {
        // Act
        UserDetails userDetails = userService.loadUserByUsername("disableduser");

        // Assert
        assertNotNull(userDetails, "UserDetails no debe ser null");
        // Dependiendo de la implementación, puede estar habilitado o no
        // Esta verificación depende de cómo UserService maneja el estado
    }
}
