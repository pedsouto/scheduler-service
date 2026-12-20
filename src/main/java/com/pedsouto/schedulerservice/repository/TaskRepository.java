package com.pedsouto.schedulerservice.repository;

import com.pedsouto.schedulerservice.entity.Task;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends MongoRepository<Task, String> {
}
