package com.ptech.gemp;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GenerateBCryptHash {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(10);
        String password = "test123";
        
        // Generar nuevo hash
        String newHash = encoder.encode(password);
        System.out.println("Nuevo hash BCrypt para '" + password + "':");
        System.out.println(newHash);
        
        // Verificar el hash actual del schema.sql
        String currentHash = "$2a$10$YTnC8Fp8yGPqzlVqh.9hY.K8X8X0KZE3fqVW3d3K7CqqJXZvZqH7O";
        boolean matches = encoder.matches(password, currentHash);
        System.out.println("\n¿El hash actual '" + currentHash + "' coincide con '" + password + "'? " + matches);
        
        // Generar más hashes para estar seguros
        System.out.println("\nGenerando 3 hashes más para comparar:");
        for (int i = 1; i <= 3; i++) {
            System.out.println(i + ". " + encoder.encode(password));
        }
    }
}
