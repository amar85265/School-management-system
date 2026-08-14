package com.example.School.management.system.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                // Disable CSRF for REST API testing
                .csrf(csrf -> csrf.disable())

                // Authorization rules
                .authorizeHttpRequests(auth -> auth

                        // Allow Role APIs without login
                        .requestMatchers("/api/roles/**")
                        .permitAll()

                        // Allow other API endpoints for now
                        .requestMatchers("/api/**")
                        .permitAll()

                        // Everything else
                        .anyRequest()
                        .permitAll()
                );

        return http.build();
    }
}
