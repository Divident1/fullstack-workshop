package com.example.taskmanager.repository;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.TaskStatus;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

/**
 * Data Access Object using Spring Data R2DBC (WebFlux).
 * Replaced Manual JdbcTemplate with ReactiveCrudRepository.
 */
@Repository
public interface TaskRepository extends ReactiveCrudRepository<Task, Long> {

    // Custom query method
    Flux<Task> findByStatus(TaskStatus status);
}
