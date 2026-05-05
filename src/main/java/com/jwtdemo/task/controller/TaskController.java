package com.jwtdemo.task.controller;

import com.jwtdemo.task.dto.TaskRequestDto;
import com.jwtdemo.task.dto.TaskResponseDto;
import com.jwtdemo.task.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public TaskResponseDto create(@Valid @RequestBody TaskRequestDto request) {
        return taskService.create(request);
    }

    @GetMapping
    public List<TaskResponseDto> findAll() {
        return taskService.findAll();
    }

    @GetMapping("/user/{userId}")
    public List<TaskResponseDto> findByUserId(@PathVariable Long userId) {
        return taskService.findByUserId(userId);
    }
}