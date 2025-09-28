package com.ty.to_do_list;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Get all tasks for a user
    public List<Task> getTasksByUser(User user) {
        return taskRepository.findByUser(user);
    }

    // Save or update a task
    public void save(Task task) {
        taskRepository.save(task);
    }

    // Delete a task by ID
    public void delete(Long id) {
        taskRepository.deleteById(id);
    }

    // Get task by ID (for edit)
    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    // Search tasks by keyword for a user
    public List<Task> searchTasks(User user, String keyword) {
        return taskRepository.findByUserAndDescriptionContainingIgnoreCase(user, keyword);
    }

    // Mark a task as completed
    public void markCompleted(Long id) {
        Optional<Task> taskOpt = taskRepository.findById(id);
        if (taskOpt.isPresent()) {
            Task task = taskOpt.get();
            task.setCompleted(true);
            taskRepository.save(task);
        }
    }
}