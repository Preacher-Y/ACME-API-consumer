package com.acme.dto;

import lombok.Builder;

import java.time.OffsetDateTime;

@Builder
public record LoginResponse(
        String email,
        String fistName,
        String lastName,
        Boolean newsletterOptIn,
        OffsetDateTime createdAt,
        String username,
        String accessToken,
        Integer expiresIn,
        String refreshToken
) {
}
