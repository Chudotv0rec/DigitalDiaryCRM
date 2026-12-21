package com.chudo.DigitalDiary.dto.auth;

public record AuthResponse(
        String token,
        String tokenType,
        Long userId,
        String username,
        String role
) {
}

