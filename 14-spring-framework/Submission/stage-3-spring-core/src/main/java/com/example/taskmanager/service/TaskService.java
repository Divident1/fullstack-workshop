package com.example.taskmanager.service;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.TaskStatus;
import com.example.taskmanager.repository.TaskRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Business logic layer for Task operations.
 *
 * NEW IN STAGE 3:
 * - @Service marks this as a Spring-managed service bean
 * - @Autowired injects TaskRepository automatically
 *
 * The business logic is identical - only the wiring changed.
 */
@Service
public class TaskService {

    private static final Logger logger = LoggerFactory.getLogger(TaskService.class);
    private final TaskRepository taskRepository;

    @Autowired
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
        logger.info("TaskService initialized by Spring");
    }

    /**
     * Creates a new task with the given title and description.
     * Validates that the title is not empty.
     *
     * @param title       The title of the task (required).
     * @param description The description of the task (optional).
     * @return The created Task object.
     * @throws IllegalArgumentException if the title is null or empty.
     */
    public Task createTask(String title, String description) {
        logger.info("Creating task with title: {}", title);
        if (title == null || title.trim().isEmpty()) {
            logger.error("Failed to create task: title is empty");
            throw new IllegalArgumentException("Task title cannot be empty");
        }
        Task task = new Task(title, description);
        return taskRepository.save(task);
    }

    /**
     * Retrieves all tasks from the database.
     *
     * @return A list of all Task objects.
     */
    public List<Task> getAllTasks() {
        logger.debug("Retrieving all tasks");
        return taskRepository.findAll();
    }

    /**
     * Retrieves a specific task by its ID.
     *
     * @param id The ID of the task to retrieve.
     * @return An Optional containing the task if found, or empty otherwise.
     */
    public Optional<Task> getTaskById(Long id) {
        logger.debug("Retrieving task by ID: {}", id);
        return taskRepository.findById(id);
    }

    /**
     * Updates the status of an existing task.
     *
     * @param id        The ID of the task to update.
     * @param newStatus The new status to set.
     * @return The updated Task object.
     * @throws IllegalArgumentException if the task is not found.
     */
    public Task updateTaskStatus(Long id, TaskStatus newStatus) {
        logger.info("Updating task status ID: {} to {}", id, newStatus);
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Task not found ID: {}", id);
                    return new IllegalArgumentException("Task not found: " + id);
                });
        task.setStatus(newStatus);
        return taskRepository.update(task);
    }

    /**
     * Updates the title and/or description of an existing task.
     * Only non-null and non-empty values will update the task.
     *
     * @param id          The ID of the task to update.
     * @param title       The new title (optional).
     * @param description The new description (optional).
     * @return The updated Task object.
     * @throws IllegalArgumentException if the task is not found.
     */
    public Task updateTask(Long id, String title, String description) {
        logger.info("Updating task ID: {}", id);
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Task not found ID: {}", id);
                    return new IllegalArgumentException("Task not found: " + id);
                });

        if (title != null && !title.trim().isEmpty()) {
            task.setTitle(title);
        }
        if (description != null) {
            task.setDescription(description);
        }
        return taskRepository.update(task);
    }

    /**
     * Deletes a task by its ID.
     *
     * @param id The ID of the task to delete.
     * @throws IllegalArgumentException if the task is not found.
     */
    public void deleteTask(Long id) {
        logger.info("Deleting task ID: {}", id);
        taskRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Task not found ID: {}", id);
                    return new IllegalArgumentException("Task not found: " + id);
                });
        taskRepository.deleteById(id);
    }

    /**
     * Retrieves all tasks that match the given status.
     *
     * @param status The status to filter tasks by.
     * @return A list of tasks with the specified status.
     */
    public List<Task> getTasksByStatus(TaskStatus status) {
        logger.debug("Retrieving tasks by status: {}", status);
        return taskRepository.findByStatus(status);
    }

    /**
     * Helper method to mark a task as completed.
     *
     * @param id The ID of the task to complete.
     * @return The updated task.
     */
    public Task completeTask(Long id) {
        return updateTaskStatus(id, TaskStatus.COMPLETED);
    }

    /**
     * Helper method to mark a task as in progress.
     *
     * @param id The ID of the task to start.
     * @return The updated task.
     */
    public Task startTask(Long id) {
        return updateTaskStatus(id, TaskStatus.IN_PROGRESS);
    }
}
