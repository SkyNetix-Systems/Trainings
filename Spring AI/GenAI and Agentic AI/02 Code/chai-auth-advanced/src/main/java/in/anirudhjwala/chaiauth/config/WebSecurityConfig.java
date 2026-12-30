package in.anirudhjwala.chaiauth.config;

import in.anirudhjwala.chaiauth.entities.enums.Permission;
import in.anirudhjwala.chaiauth.filters.JwtAuthFilter;
import in.anirudhjwala.chaiauth.handlers.OAuth2SuccessHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static in.anirudhjwala.chaiauth.entities.enums.Permission.*;
import static in.anirudhjwala.chaiauth.entities.enums.Role.ADMIN;
import static in.anirudhjwala.chaiauth.entities.enums.Role.HR;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
@EnableMethodSecurity(securedEnabled = true)
public class WebSecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;
    private final OAuth2SuccessHandler oAuth2SuccessHandler;

    private static final String[] publicRoutes = {
            "/jobs", "/auth/**", "/welcome.html"
    };

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) {
        httpSecurity
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(publicRoutes).permitAll()

                        // .requestMatchers("/jobs/**").hasAnyRole(ADMIN.name())

                        // .requestMatchers(HttpMethod.GET, "/jobs/**").permitAll()
                        // .requestMatchers(HttpMethod.POST, "/jobs/**").hasAnyRole(HR.name(), ADMIN.name())

                        // .requestMatchers(HttpMethod.POST, "/jobs/**").hasAnyAuthority(JOB_CREATE.name())
                        // .requestMatchers(HttpMethod.GET, "/jobs/**").hasAnyAuthority(JOB_VIEW.name())
                        // .requestMatchers(HttpMethod.PUT, "/jobs/**").hasAnyAuthority(JOB_UPDATE.name())
                        // .requestMatchers(HttpMethod.DELETE, "/jobs/**").hasAnyAuthority(JOB_DELETE.name())

                        .anyRequest().authenticated()
                )
                .csrf(csrfConfig -> csrfConfig.disable())
                .sessionManagement(sessionConfig -> sessionConfig
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .oauth2Login(oauth2Config -> oauth2Config
                        .successHandler(oAuth2SuccessHandler)
                        .failureUrl("/login?error=true")
                );

        return httpSecurity.build();
    }

    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) {
        return configuration.getAuthenticationManager();
    }

}





