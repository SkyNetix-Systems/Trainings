package com.learn.toolcalling.dto;

public record LoanStatusResponse(
        String applicationId,
        String status,
        String message
) {
}
