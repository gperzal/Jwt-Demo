package com.jwtdemo.user.dto;

import com.jwtdemo.user.model.Role;

public record UserResponseDto(
        Long id,
        String fullName,
        String email,
        Role role
) {
}