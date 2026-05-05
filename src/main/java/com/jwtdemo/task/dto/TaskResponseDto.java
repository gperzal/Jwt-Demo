package com.jwtdemo.task.dto;

public record TaskResponseDto(
        Long id,
        String title,
        String description,
        boolean completed,
        Long userId,
        String userEmail
) {
}