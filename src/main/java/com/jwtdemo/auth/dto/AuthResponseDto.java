package com.jwtdemo.auth.dto;

public record AuthResponseDto(
        String token,
        String tokenType
) {
}