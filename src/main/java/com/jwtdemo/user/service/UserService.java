package com.jwtdemo.user.service;

import com.jwtdemo.user.dto.UserResponseDto;
import com.jwtdemo.user.mapper.UserMapper;
import com.jwtdemo.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<UserResponseDto> findAll() {
        return userRepository.findAll()
                .stream()
                .map(UserMapper::toResponseDto)
                .toList();
    }

    public UserResponseDto findById(Long id) {
        return userRepository.findById(id)
                .map(UserMapper::toResponseDto)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }
}