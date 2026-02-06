package com.ptech.gemp.config.security;

import io.jsonwebtoken.Claims;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitarios para JwtTokenProvider
 */
@SpringBootTest
@AutoConfigureMockMvc  // Para compartir el mismo contexto con otros tests
@ActiveProfiles("test")
class JwtTokenProviderTest {

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    private String testUsername;
    private Integer testUserId;
    private String testRole;

    @BeforeEach
    void setUp() {
        testUsername = "testuser";
        testUserId = 1;
        testRole = "ROLE_USER";
    }

    @Test
    void generateAccessToken_deberiaGenerarTokenValido() {
        // Act
        String token = jwtTokenProvider.generateAccessToken(testUsername, testUserId, testRole);

        // Assert
        assertNotNull(token, "El token no debe ser null");
        assertFalse(token.isEmpty(), "El token no debe estar vacío");
        assertTrue(token.startsWith("eyJ"), "El token debe tener formato JWT");
    }

    @Test
    void generateRefreshToken_deberiaGenerarTokenValido() {
        // Act
        String token = jwtTokenProvider.generateRefreshToken(testUsername);

        // Assert
        assertNotNull(token, "El refresh token no debe ser null");
        assertFalse(token.isEmpty(), "El refresh token no debe estar vacío");
        assertTrue(token.startsWith("eyJ"), "El refresh token debe tener formato JWT");
    }

    @Test
    void validateToken_conTokenValido_deberiaRetornarTrue() {
        // Arrange
        String token = jwtTokenProvider.generateAccessToken(testUsername, testUserId, testRole);

        // Act
        boolean isValid = jwtTokenProvider.validateToken(token);

        // Assert
        assertTrue(isValid, "El token válido debe pasar la validación");
    }

    @Test
    void validateToken_conTokenInvalido_deberiaRetornarFalse() {
        // Arrange
        String invalidToken = "token.invalido.aqui";

        // Act
        boolean isValid = jwtTokenProvider.validateToken(invalidToken);

        // Assert
        assertFalse(isValid, "El token inválido no debe pasar la validación");
    }

    @Test
    void validateToken_conTokenModificado_deberiaRetornarFalse() {
        // Arrange
        String token = jwtTokenProvider.generateAccessToken(testUsername, testUserId, testRole);
        String modifiedToken = token.substring(0, token.length() - 10) + "MODIFICADO";

        // Act
        boolean isValid = jwtTokenProvider.validateToken(modifiedToken);

        // Assert
        assertFalse(isValid, "El token modificado no debe pasar la validación");
    }

    @Test
    void getUsernameFromToken_deberiaExtraerUsernameCorrectamente() {
        // Arrange
        String token = jwtTokenProvider.generateAccessToken(testUsername, testUserId, testRole);

        // Act
        String extractedUsername = jwtTokenProvider.getUsernameFromToken(token);

        // Assert
        assertEquals(testUsername, extractedUsername, "El username extraído debe coincidir");
    }

    @Test
    void getUserIdFromToken_deberiaExtraerUserIdCorrectamente() {
        // Arrange
        String token = jwtTokenProvider.generateAccessToken(testUsername, testUserId, testRole);

        // Act
        Integer extractedUserId = jwtTokenProvider.getUserIdFromToken(token);

        // Assert
        assertEquals(testUserId, extractedUserId, "El userId extraído debe coincidir");
    }

    @Test
    void getRoleFromToken_deberiaExtraerRoleCorrectamente() {
        // Arrange
        String token = jwtTokenProvider.generateAccessToken(testUsername, testUserId, testRole);

        // Act
        String extractedRole = jwtTokenProvider.getRoleFromToken(token);

        // Assert
        assertEquals(testRole, extractedRole, "El role extraído debe coincidir");
    }

    @Test
    void isTokenExpired_conTokenReciente_deberiaRetornarFalse() {
        // Arrange
        String token = jwtTokenProvider.generateAccessToken(testUsername, testUserId, testRole);

        // Act
        boolean isExpired = jwtTokenProvider.isTokenExpired(token);

        // Assert
        assertFalse(isExpired, "El token recién generado no debe estar expirado");
    }

    @Test
    void isRefreshToken_conAccessToken_deberiaRetornarFalse() {
        // Arrange
        String accessToken = jwtTokenProvider.generateAccessToken(testUsername, testUserId, testRole);

        // Act
        boolean isRefresh = jwtTokenProvider.isRefreshToken(accessToken);

        // Assert
        assertFalse(isRefresh, "Un access token no debe ser identificado como refresh token");
    }

    @Test
    void isRefreshToken_conRefreshToken_deberiaRetornarTrue() {
        // Arrange
        String refreshToken = jwtTokenProvider.generateRefreshToken(testUsername);

        // Act
        boolean isRefresh = jwtTokenProvider.isRefreshToken(refreshToken);

        // Assert
        assertTrue(isRefresh, "Un refresh token debe ser identificado correctamente");
    }

    @Test
    void isRefreshTokenTooOld_conTokenReciente_deberiaRetornarFalse() {
        // Arrange
        String refreshToken = jwtTokenProvider.generateRefreshToken(testUsername);

        // Act
        boolean isTooOld = jwtTokenProvider.isRefreshTokenTooOld(refreshToken);

        // Assert
        assertFalse(isTooOld, "Un refresh token recién generado no debe ser muy antiguo");
    }

    @Test
    void getAccessTokenExpiration_deberiaRetornarValorConfigurdo() {
        // Act
        long expiration = jwtTokenProvider.getAccessTokenExpiration();

        // Assert
        assertTrue(expiration > 0, "La expiración debe ser mayor a 0");
        assertEquals(3600, expiration, "Debe coincidir con el valor en application-test.properties");
    }

    @Test
    void accessTokenYRefreshToken_deberianSerDiferentes() {
        // Arrange & Act
        String accessToken = jwtTokenProvider.generateAccessToken(testUsername, testUserId, testRole);
        String refreshToken = jwtTokenProvider.generateRefreshToken(testUsername);

        // Assert
        assertNotEquals(accessToken, refreshToken, "Access token y refresh token deben ser diferentes");
    }

    @Test
    void generarMultiplesTokens_deberianSerUnicos() {
        // Arrange & Act
        String token1 = jwtTokenProvider.generateAccessToken(testUsername, testUserId, testRole);
        // Esperar 1 segundo para que la fecha de emisión (iat) sea diferente
        // JWT usa segundos para iat, no milisegundos
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        String token2 = jwtTokenProvider.generateAccessToken(testUsername, testUserId, testRole);

        // Assert
        assertNotEquals(token1, token2, "Tokens generados en momentos diferentes deben ser únicos");
    }

    @Test
    void validarToken_conTokenNull_deberiaRetornarFalse() {
        // Act
        boolean isValid = jwtTokenProvider.validateToken(null);

        // Assert
        assertFalse(isValid, "Un token null no debe ser válido");
    }

    @Test
    void validarToken_conTokenVacio_deberiaRetornarFalse() {
        // Act
        boolean isValid = jwtTokenProvider.validateToken("");

        // Assert
        assertFalse(isValid, "Un token vacío no debe ser válido");
    }
}
