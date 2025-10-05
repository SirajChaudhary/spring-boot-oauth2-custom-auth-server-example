package com.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/v1/employees/**").authenticated() // protect employee APIs
                )
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt() // validate JWT tokens
                )
                .csrf(csrf -> csrf.disable()); // disable CSRF for simplicity (if using Postman)

        return http.build();
    }
}
