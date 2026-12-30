package com.skynetix.spring.auth.app.security;
import com.skynetix.spring.auth.app.utils.JwtUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws
            ServletException,
            IOException {
        // get the token from the request header , validate it and get email from it
        // if the token is not there or invalid skip storing authentication in the context
        String authHeader = request.getHeader("Authorization");
        String jwtToken = null;
        if (authHeader!=null && !authHeader.isEmpty()) {
            jwtToken = authHeader.substring(7);
            String email = JwtUtils.validateJwtToken(jwtToken);
            if (!email.isEmpty()) {
                UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(email,
                        null,
                        null);
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            }
        }
        filterChain.doFilter(request, response);
    }
}
