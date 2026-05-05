package com.jwtdemo.auth.dto;

import com.jwtdemo.user.model.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegisterRequestDto(
        @NotBlank(message = "El nombre completo es obligatorio")
        String fullName,

        @Email(message = "El correo no tiene un formato válido")
        @NotBlank(message = "El correo es obligatorio")
        String email,

        @NotBlank(message = "La contraseña es obligatoria")
        String password,

        @NotNull(message = "El rol es obligatorio")
        Role role
) {
}