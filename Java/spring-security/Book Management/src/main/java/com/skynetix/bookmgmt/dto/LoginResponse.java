package com.skynetix.bookmgmt.dto;

public record LoginResponse(String accessToken, String tokenType, long expiresInSeconds) {}
