package com.pedsouto.schedulerservice.controller;

import com.pedsouto.schedulerservice.dto.TaskDto;
import com.pedsouto.schedulerservice.enums.NotificationStatus;
import com.pedsouto.schedulerservice.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskDto> createTask(@RequestBody TaskDto taskDto, @RequestHeader("Authorization") String authorizationHeader) {
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.createTask(authorizationHeader, taskDto));
    }

    @GetMapping
    public ResponseEntity<List<TaskDto>> findTasksByUserEmail(@RequestHeader("Authorization") String authorizationHeader) {
        return ResponseEntity.ok(taskService.findTasksByUserEmail(authorizationHeader));
    }

    @GetMapping("/events")
    public ResponseEntity<List<TaskDto>> findScheduledTasksByPeriod(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate, Authentication authentication) {

        return ResponseEntity.ok(taskService.findScheduledTasksByPeriod(startDate, endDate, authentication.getName()));
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<TaskDto> updateTask(@PathVariable String taskId, @RequestBody TaskDto taskDto, @RequestHeader("Authorization") String authorizationHeader) {
        return ResponseEntity.ok(taskService.updateTask(authorizationHeader, taskId, taskDto));
    }

    @PatchMapping("/{taskId}/status")
    public ResponseEntity<TaskDto> updateNotificationStatus(@PathVariable String taskId, @RequestParam NotificationStatus status, @RequestHeader("Authorization") String authorizationHeader) {
        return ResponseEntity.ok(taskService.updateNotificationStatus(authorizationHeader, taskId, status));
    }
}
