package com.pedsouto.schedulerservice.service;

import com.pedsouto.schedulerservice.dto.TaskDto;
import com.pedsouto.schedulerservice.entity.Task;
import com.pedsouto.schedulerservice.enums.NotificationStatus;
import com.pedsouto.schedulerservice.mapper.TaskMapper;
import com.pedsouto.schedulerservice.repository.TaskRepository;
import com.pedsouto.schedulerservice.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;
    private final JwtUtil jwtUtil;

    public TaskDto createTask(String authorizationHeader, TaskDto taskDto) {
        String email = jwtUtil.extractUsername(authorizationHeader);

        TaskDto updatedTaskDto = new TaskDto(null, taskDto.taskName(), taskDto.description(), LocalDateTime.now(), taskDto.eventDate(), email, null, NotificationStatus.PENDING);

        Task task = taskMapper.toEntity(updatedTaskDto);

        return taskMapper.toDto(taskRepository.save(task));
    }
}
