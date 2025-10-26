package com.tienda.carrito.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.Customizer;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Desactiva CSRF para permitir formularios
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll() // Permite todo sin login
                )
                .httpBasic(Customizer.withDefaults()); // Habilita autenticación básica si la necesitas

        return http.build();
    }
}

