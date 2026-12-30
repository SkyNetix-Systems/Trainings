
package com.skynetix.userservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.List;

@Configuration
public class ApplicationConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http

                // Configure stateless session management.
                // Spring Security will not create or use HTTP sessions.
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                // Disable CSRF for stateless JWT-based REST APIs.
                .csrf(csrf -> csrf.disable())

                // Enable CORS using our custom configuration.
                .cors(cors ->
                        cors.configurationSource(corsConfigurationSource())
                )

                // Disable HTTP Basic authentication.
                .httpBasic(basic -> basic.disable())

                // Disable default form-based authentication.
                .formLogin(form -> form.disable())

                // Configure endpoint authorization rules.
                .authorizeHttpRequests(auth -> auth

                        // Allow browser CORS preflight requests.
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        // Require authentication for user service endpoints.
                        .requestMatchers("/api/users/**").authenticated()

                        // Allow all remaining endpoints.
                        .anyRequest().permitAll()
                ).addFilter(new Jwt);

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        // Create CORS configuration.
        CorsConfiguration configuration = new CorsConfiguration();

        // Specify allowed frontend origins.
        // Never combine "*" with credentials enabled.
        configuration.setAllowedOrigins(
                List.of("http://localhost:5173")
        );

        // Specify allowed HTTP methods.
        configuration.setAllowedMethods(
                Arrays.asList(
                        "GET", "POST", "PUT",
                        "DELETE", "PATCH", "OPTIONS"
                )
        );

        // Allow all request headers, including Authorization.
        configuration.setAllowedHeaders(List.of("*"));

        // Allow credentials such as cookies.
        // Set true only when your application requires cross-origin credentials.
        configuration.setAllowCredentials(true);

        // Allow frontend JavaScript to read the Authorization response header.
        configuration.setExposedHeaders(
                List.of("Authorization")
        );

        // Cache preflight response for 3600 seconds.
        configuration.setMaxAge(3600L);

        // Register CORS configuration for all endpoints.
        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", configuration);

        return source;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // BCrypt hashes passwords securely using a salt.
        return new BCryptPasswordEncoder();
    }
}