package com.example.incidentmanagement.configaration;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher; // Import this

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(authorize -> authorize
                // Allow POST requests to /api/incidents without authentication
                .requestMatchers(new AntPathRequestMatcher("/api/incidents", "POST")).permitAll()
                // All other requests require authentication
                .anyRequest().authenticated()
            )
            // Disable CSRF for simplicity in a microservice context,
            // as it's typically handled by other mechanisms or not needed for stateless APIs.
            .csrf(AbstractHttpConfigurer::disable);

        return http.build();
    }
}

