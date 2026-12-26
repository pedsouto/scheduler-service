package com.pedsouto.schedulerservice.repository;

import com.pedsouto.schedulerservice.entity.Task;
import com.pedsouto.schedulerservice.enums.NotificationStatus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepository extends MongoRepository<Task, String> {

    List<Task> findByUserEmailAndNotificationStatusAndEventDateBetween(String userEmail, NotificationStatus notificationStatus, LocalDateTime startDate, LocalDateTime endDate);

    List<Task> findByUserEmail(String userEmail);

    Optional<Task> findByIdAndUserEmail(String id, String userEmail);
}
