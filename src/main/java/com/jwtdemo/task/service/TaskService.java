package com.jwtdemo.task.service;

import com.jwtdemo.task.dto.TaskRequestDto;
import com.jwtdemo.task.dto.TaskResponseDto;
import com.jwtdemo.task.mapper.TaskMapper;
import com.jwtdemo.task.model.TaskEntity;
import com.jwtdemo.task.repository.TaskRepository;
import com.jwtdemo.user.model.UserEntity;
import com.jwtdemo.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskResponseDto create(TaskRequestDto request) {
        UserEntity user = userRepository.findById(request.userId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        TaskEntity task = TaskEntity.builder()
                .title(request.title())
                .description(request.description())
                .completed(false)
                .user(user)
                .build();

        TaskEntity savedTask = taskRepository.save(task);

        return TaskMapper.toResponseDto(savedTask);
    }

    public List<TaskResponseDto> findAll() {
        return taskRepository.findAll()
                .stream()
                .map(TaskMapper::toResponseDto)
                .toList();
    }

    public List<TaskResponseDto> findByUserId(Long userId) {
        return taskRepository.findByUserId(userId)
                .stream()
                .map(TaskMapper::toResponseDto)
                .toList();
    }
}