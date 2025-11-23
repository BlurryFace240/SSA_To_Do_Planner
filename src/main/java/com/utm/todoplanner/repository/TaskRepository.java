package com.utm.todoplanner.repository;

import com.utm.todoplanner.entity.Task;
import com.utm.todoplanner.entity.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatus(TaskStatus status);
}
