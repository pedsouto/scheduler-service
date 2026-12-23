package com.pedsouto.schedulerservice.service;

import com.pedsouto.schedulerservice.dto.TaskDto;
import com.pedsouto.schedulerservice.entity.Task;
import com.pedsouto.schedulerservice.enums.NotificationStatus;
import com.pedsouto.schedulerservice.mapper.TaskMapper;
import com.pedsouto.schedulerservice.repository.TaskRepository;
import com.pedsouto.schedulerservice.security.JwtUtil;
import io.jsonwebtoken.JwtException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;
    private final JwtUtil jwtUtil;

    public TaskDto createTask(String authorizationHeader, TaskDto taskDto) {
        String email = extractUserEmail(authorizationHeader);

        TaskDto updatedTaskDto = new TaskDto(null, taskDto.taskName(), taskDto.description(), LocalDateTime.now(), taskDto.eventDate(), email, null, NotificationStatus.PENDING);

        Task task = taskMapper.toEntity(updatedTaskDto);

        return taskMapper.toDto(taskRepository.save(task));
    }

    public List<TaskDto> findTasksByUserEmail(String authorizationHeader) {
        String email = extractUserEmail(authorizationHeader);

        List<Task> tasks = taskRepository.findByUserEmail(email);

        return taskMapper.toDtoList(tasks);
    }

    public List<TaskDto> findScheduledTasksByPeriod(LocalDateTime startDate, LocalDateTime endDate) {
        List<Task> tasks = taskRepository.findByEventDateBetweenAndNotificationStatus(startDate, endDate, NotificationStatus.PENDING);

        return taskMapper.toDtoList(tasks);
    }

    private String extractUserEmail(String authorizationHeader) {
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Cabeçalho de autorização inválido");
        }

        String token = authorizationHeader.substring(7).trim();

        if (token.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token de autorização inválido");
        }

        try {
            return jwtUtil.extractUsername(token);
        } catch (JwtException | IllegalArgumentException exception) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token inválido");
        }
    }
}
