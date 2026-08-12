package com.velsis.teste.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // 1. Desabilita CSRF para permitir requisições REST e acesso ao H2 Console
            .csrf(csrf -> csrf.disable())
            
            // 2. Define quais URLs são públicas
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/usuarios/**").permitAll() // Libera seus endpoints
                .requestMatchers("/h2-console/**").permitAll()   // Libera o H2 Console
                .anyRequest().authenticated()
            )
            
            // 3. Libera a exibição de frames (Obrigatório para o H2 Console abrir)
            .headers(headers -> headers
                .frameOptions(frame -> frame.sameOrigin())
            );

        return http.build();
    }
}