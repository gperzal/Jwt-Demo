package com.jwtdemo.user.mapper;

import com.jwtdemo.user.dto.UserResponseDto;
import com.jwtdemo.user.model.UserEntity;

public class UserMapper {

    private UserMapper() {
    }

    public static UserResponseDto toResponseDto(UserEntity user) {
        return new UserResponseDto(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole()
        );
    }
}