package com.ptech.gemp.controller;

import com.ptech.gemp.config.security.JwtTokenProvider;
import com.ptech.gemp.domain.Users;
import com.ptech.gemp.dto.JwtAuthResponse;
import com.ptech.gemp.dto.LoginRequest;
import com.ptech.gemp.dto.RefreshTokenRequest;
import com.ptech.gemp.dto.TokenCheckResponse;
import com.ptech.gemp.mappers.UsersMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private UsersMapper usersMapper;

    /**
     * Endpoint de login - autentica usuario y retorna JWT tokens
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            // Autenticar usando AuthenticationManager (mismo flujo que OAuth2)
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    loginRequest.getUsername(),
                    loginRequest.getPassword()
                )
            );

            // Obtener objeto Users completo para extraer userId y role
            Users user = usersMapper.findByUsername(loginRequest.getUsername());
            
            if (user == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(createErrorResponse("Usuario no encontrado"));
            }

            // Generar tokens JWT
            String accessToken = jwtTokenProvider.generateAccessToken(
                user.getUsername(), 
                user.getId_usuarios(), 
                user.getRole()
            );
            
            String refreshToken = jwtTokenProvider.generateRefreshToken(user.getUsername());

            // Retornar respuesta con tokens y datos del usuario
            JwtAuthResponse response = new JwtAuthResponse(
                accessToken,
                refreshToken,
                jwtTokenProvider.getAccessTokenExpiration(),
                user.getId_usuarios(),
                user.getUsername(),
                user.getRole()
            );

            return ResponseEntity.ok(response);

        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(createErrorResponse("Credenciales inválidas"));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(createErrorResponse("Error de autenticación: " + e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(createErrorResponse("Error interno del servidor"));
        }
    }

    /**
     * Endpoint para refrescar access token usando refresh token
     */
    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestBody RefreshTokenRequest refreshRequest) {
        try {
            String refreshToken = refreshRequest.getRefreshToken();

            // Validar que sea un refresh token
            if (!jwtTokenProvider.isRefreshToken(refreshToken)) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(createErrorResponse("El token proporcionado no es un refresh token"));
            }

            // Validar que el token no esté expirado
            if (jwtTokenProvider.isTokenExpired(refreshToken)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(createErrorResponse("El refresh token ha expirado. Por favor, inicie sesión nuevamente"));
            }

            // Validar que el refresh token no sea muy antiguo
            if (jwtTokenProvider.isRefreshTokenTooOld(refreshToken)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(createErrorResponse("El refresh token es muy antiguo. Por favor, inicie sesión nuevamente"));
            }

            // Validar token
            if (!jwtTokenProvider.validateToken(refreshToken)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(createErrorResponse("Refresh token inválido"));
            }

            // Extraer username del refresh token
            String username = jwtTokenProvider.getUsernameFromToken(refreshToken);

            // Obtener datos del usuario
            Users user = usersMapper.findByUsername(username);
            
            if (user == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(createErrorResponse("Usuario no encontrado"));
            }

            // Generar nuevo access token
            String newAccessToken = jwtTokenProvider.generateAccessToken(
                user.getUsername(),
                user.getId_usuarios(),
                user.getRole()
            );

            // Retornar solo el nuevo access token
            Map<String, Object> response = new HashMap<>();
            response.put("accessToken", newAccessToken);
            response.put("expiresIn", jwtTokenProvider.getAccessTokenExpiration());
            response.put("tokenType", "Bearer");

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(createErrorResponse("Error al refrescar token: " + e.getMessage()));
        }
    }

    /**
     * Endpoint para validar token - verifica si el token es válido y no ha expirado
     */
    @PostMapping("/check")
    public ResponseEntity<TokenCheckResponse> checkToken(@RequestBody Map<String, String> request) {
        try {
            String token = request.get("token");

            if (token == null || token.trim().isEmpty()) {
                return ResponseEntity.ok(new TokenCheckResponse(
                    false, 
                    false, 
                    "No se proporcionó ningún token"
                ));
            }

            // Verificar si está expirado
            if (jwtTokenProvider.isTokenExpired(token)) {
                return ResponseEntity.ok(new TokenCheckResponse(
                    false, 
                    true, 
                    "El token ha expirado. Por favor, inicie sesión nuevamente"
                ));
            }

            // Validar token
            if (!jwtTokenProvider.validateToken(token)) {
                return ResponseEntity.ok(new TokenCheckResponse(
                    false, 
                    false, 
                    "El token no es válido o tiene un formato incorrecto"
                ));
            }

            // Token válido - extraer información
            String username = jwtTokenProvider.getUsernameFromToken(token);
            Integer userId = jwtTokenProvider.getUserIdFromToken(token);
            String role = jwtTokenProvider.getRoleFromToken(token);

            TokenCheckResponse response = new TokenCheckResponse(
                true,
                false,
                "Token válido y activo",
                userId,
                username,
                role
            );

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity.ok(new TokenCheckResponse(
                false, 
                false, 
                "Error al validar el token: " + e.getMessage()
            ));
        }
    }

    /**
     * Método helper para crear respuestas de error consistentes
     */
    private Map<String, String> createErrorResponse(String message) {
        Map<String, String> error = new HashMap<>();
        error.put("error", "authentication_error");
        error.put("message", message);
        return error;
    }
}
