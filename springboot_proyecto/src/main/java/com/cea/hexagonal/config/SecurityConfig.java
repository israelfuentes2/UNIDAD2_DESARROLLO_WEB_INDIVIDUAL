package com.cea.hexagonal.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable()) // Desactivar CSRF para pruebas
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/v1/**").permitAll() // PERMITIR tus endpoints
                .anyRequest().permitAll() // Permitir todo lo demás
            )
            .httpBasic(httpBasic -> httpBasic.disable()) // Desactivar login básico
            .formLogin(form -> form.disable()); // Desactivar formulario de login

        return http.build();
    }
}
