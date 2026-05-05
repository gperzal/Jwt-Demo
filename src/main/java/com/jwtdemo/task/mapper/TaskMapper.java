package com.jwtdemo.task.mapper;

import com.jwtdemo.task.dto.TaskResponseDto;
import com.jwtdemo.task.model.TaskEntity;

public class TaskMapper {

    private TaskMapper() {
    }

    public static TaskResponseDto toResponseDto(TaskEntity task) {
        return new TaskResponseDto(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.isCompleted(),
                task.getUser().getId(),
                task.getUser().getEmail()
        );
    }
}