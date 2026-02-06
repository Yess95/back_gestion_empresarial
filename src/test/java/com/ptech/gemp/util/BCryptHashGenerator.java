package com.ptech.gemp.util;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
public class BCryptHashGenerator {

    @Test
    void generateBCryptHashForTest123() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(10);
        String password = "test123";
        
        // Verificar el hash actual del schema.sql
        String currentHash = "$2a$10$YTnC8Fp8yGPqzlVqh.9hY.K8X8X0KZE3fqVW3d3K7CqqJXZvZqH7O";
        boolean matches = encoder.matches(password, currentHash);
        System.out.println("========================================");
        System.out.println("¿El hash actual coincide con '" + password + "'? " + matches);
        
        // Generar nuevo hash
        String newHash = encoder.encode(password);
        System.out.println("\nNuevo hash BCrypt para '" + password + "':");
        System.out.println(newHash);
        
        // Generar más hashes para estar seguros
        System.out.println("\nGenerando 3 hashes más para comparar:");
        for (int i = 1; i <= 3; i++) {
            System.out.println(i + ". " + encoder.encode(password));
        }
        System.out.println("========================================");
    }
}
