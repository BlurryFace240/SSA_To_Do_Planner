package com.utm.todoplanner.repository;

import com.utm.todoplanner.entity.TaskAudit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskAuditRepository extends JpaRepository<TaskAudit, Long> {
}
