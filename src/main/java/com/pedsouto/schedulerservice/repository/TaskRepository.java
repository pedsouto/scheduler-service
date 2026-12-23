package com.pedsouto.schedulerservice.repository;

import com.pedsouto.schedulerservice.entity.Task;
import com.pedsouto.schedulerservice.enums.NotificationStatus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TaskRepository extends MongoRepository<Task, String> {

    List<Task> findByEventDateBetweenAndNotificationStatus(LocalDateTime startDate, LocalDateTime endDate, NotificationStatus status);

    List<Task> findByUserEmail(String userEmail);
}
