package com.utm.todoplanner.service;

import com.utm.todoplanner.entity.Task;
import com.utm.todoplanner.entity.TaskStatus;
import com.utm.todoplanner.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public List<Task> getAllTasks() {
        return repo.findAll();
    }

    public List<Task> getTasksByStatus(TaskStatus status) {
        return repo.findByStatus(status);
    }

    public Task createTask(Task task) {
        if (task.getStatus() == null) task.setStatus(TaskStatus.TODO);
        if (task.getDueDate() == null) task.setDueDate(LocalDate.now().plusWeeks(1));
        return repo.save(task);
    }

    public Task updateTask(Task task) {
        return repo.save(task);
    }

    public void deleteTask(Long id) {
        repo.deleteById(id);
    }

    public Task changeStatus(Long id, TaskStatus newStatus) {
        Task t = repo.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
        t.setStatus(newStatus);
        return repo.save(t);
    }

    public Task getTaskById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
    }
}
