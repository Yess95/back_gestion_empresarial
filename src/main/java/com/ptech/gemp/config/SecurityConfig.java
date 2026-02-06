package com.ptech.gemp.config;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.ptech.gemp.config.security.JwtAuthenticationFilter;
import com.ptech.gemp.service.UserService;

import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

   @Autowired
   private UserService userService; // user detail service impl

   @Autowired
   private JwtAuthenticationFilter jwtAuthenticationFilter;

   @Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        .csrf(csrf -> csrf.disable())
        .cors(cors -> cors.configurationSource(corsConfigurationSource()))
        .sessionManagement(session -> session
            .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        )
        .authorizeHttpRequests(auth -> auth

            // 🔓 Swagger
            .requestMatchers(
                "/v3/api-docs/**",
                "/swagger-ui/**",
                "/swagger-ui/index.html"
            ).permitAll()

            // 🔓 Públicos
            .requestMatchers(
                "/",
                "/api/auth/**",
                "/actuator/health"
            ).permitAll()

            // 🔐 Protegidos
            .requestMatchers("/api/**").hasRole("ADMIN")

            // ❌ Todo lo demás bloqueado
            .anyRequest().denyAll()
        )
        .exceptionHandling(ex -> ex
            .authenticationEntryPoint((request, response, authException) ->
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized")
            )
        )
        .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

    return http.build();
}


   @Bean
   public AuthenticationManager authenticationManager() throws Exception {
      DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userService);
      provider.setPasswordEncoder(passwordEncoder());
      return new ProviderManager(provider);
   }

   // @Bean
   // public AuthenticationManager authenticationManager(AuthenticationProvider
   // provider) throws Exception {
   // return new ProviderManager(provider);
   // }

   // @Bean
   // public AuthenticationProvider customaAthenticationProvider() {
   // DaoAuthenticationProvider provider = new
   // DaoAuthenticationProvider(userService);
   // provider.setPasswordEncoder(passwordEncoder());
   // return provider;
   // }

   @Bean
   public PasswordEncoder passwordEncoder() {
      return new BCryptPasswordEncoder(10);
   }

   @Bean
   public CorsConfigurationSource corsConfigurationSource() {
      CorsConfiguration configuration = new CorsConfiguration();
      configuration.setAllowedOrigins(Arrays.asList("*"));
      configuration.setAllowedMethods(Arrays.asList("POST", "GET", "PUT", "OPTIONS", "DELETE"));
      configuration.setAllowedHeaders(Arrays.asList("*"));
      configuration.setExposedHeaders(Arrays.asList("Authorization"));

      UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
      source.registerCorsConfiguration("/**", configuration);
      return source;
   }
}
