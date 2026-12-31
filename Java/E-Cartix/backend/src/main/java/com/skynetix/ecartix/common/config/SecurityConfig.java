package com.skynetix.ecartix.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        // Public Actuator health endpoints
                        .requestMatchers(request -> {
                            String uri = request.getRequestURI();
                            return uri.equals("/api/v1/actuator/health")
                                    || uri.startsWith("/api/v1/actuator/health/");
                        }).permitAll()

                        // Public product endpoints
                        .requestMatchers(request ->
                                request.getRequestURI().startsWith("/api/v1/products/")
                        ).permitAll()

                        // Account registration is public; /auth/me requires login
                        .requestMatchers(request ->
                                request.getRequestURI().equals("/api/v1/auth/register")
                        ).permitAll()

                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
