package com.skynetix.spring.auth.app.security;
public class ApiRoutes {
    static String[] publicRoutes = {
            "/api/users/register",
            "/api/users/login",
            "/api/users/verify-email",
            "/api/users/send-password-reset-mail",
            "/api/users/reset-password"
    };
}
