package com.futureprograms.socios.security; // <-- Ajusta el package al de tu proyecto

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfigurationSource;
import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    // Spring Boot inyectará automáticamente el bean de tu clase CorsConfig
    private final CorsConfigurationSource corsConfigurationSource;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // 1. Enlazamos tu configuración de CORS existente
            .cors(cors -> cors.configurationSource(corsConfigurationSource))
            
            // 2. Desactivamos CSRF (Obligatorio para que funcione tu POST de emails)
            .csrf(csrf -> csrf.disable()) 
            
            // 3. Autorizamos el acceso público a tus controladores
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/socios", "/api/email/socios").permitAll() 
                .anyRequest().permitAll() // Permite todo lo demás temporalmente para tus pruebas
            );

        return http.build();
    }
}