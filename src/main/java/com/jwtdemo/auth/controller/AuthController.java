package com.jwtdemo.auth.controller;

import com.jwtdemo.auth.dto.AuthRequestDto;
import com.jwtdemo.auth.dto.AuthResponseDto;
import com.jwtdemo.auth.dto.RegisterRequestDto;
import com.jwtdemo.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public AuthResponseDto register(@Valid @RequestBody RegisterRequestDto request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponseDto login(@Valid @RequestBody AuthRequestDto request) {
        return authService.login(request);
    }
}