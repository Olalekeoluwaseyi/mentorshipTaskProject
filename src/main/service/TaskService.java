package main.service;

import main.exception.DuplicateTaskIdException;
import main.exception.TaskNotFoundException;
import main.model.Task;
import main.model.TaskPriority;
import main.model.TaskStatus;
import main.repository.TaskRepository;

import java.util.List;

public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public Task createTask(Long id, String title, TaskPriority priority) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Task title cannot be empty");
        }
        if (repository.findById(id).isPresent()) {
            throw new DuplicateTaskIdException("Task with ID " + id + " already exists");
        }
        Task newTask = new Task(id, title.trim(), priority);
        return repository.save(newTask);
    }

    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    public Task getTaskById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task with ID " + id + " not found"));
    }

    public Task updateTaskStatus(Long id, TaskStatus newStatus) {
        Task task = getTaskById(id);
        task.setStatus(newStatus);
        return task;
    }

    public void deleteTask(Long id) {
        if (!repository.deleteById(id)) {
            throw new TaskNotFoundException("Task with ID " + id + " not found to delete");
        }
    }

    public List<Task> filterByStatus(TaskStatus status) {
        return repository.findByStatus(status);
    }

    public List<Task> filterByPriority(TaskPriority priority) {
        return repository.findByPriority(priority);
    }
}