package com.utm.todoplanner.listeners;

import com.utm.todoplanner.entity.TaskAudit;
import com.utm.todoplanner.events.TaskCreatedEvent;
import com.utm.todoplanner.events.TaskDeletedEvent;
import com.utm.todoplanner.events.TaskStatusChangedEvent;
import com.utm.todoplanner.repository.TaskAuditRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class TaskAuditListener {

    private final Logger log = LoggerFactory.getLogger(this.getClass());

    private final TaskAuditRepository auditRepository;

    @EventListener
    public void onTaskCreated(TaskCreatedEvent event) {
        TaskAudit audit = TaskAudit.builder()
                .taskId(event.getTask().getId())
                .action("TASK_CREATED")
                .newStatus(event.getTask().getStatus().name())
                .timestamp(LocalDateTime.now())
                .build();

        log.info("Task created: {}", audit.toString());
        auditRepository.save(audit);
    }

    @EventListener
    public void onTaskStatusChanged(TaskStatusChangedEvent event) {
        TaskAudit audit = TaskAudit.builder()
                .taskId(event.getTask().getId())
                .action("STATUS_CHANGED")
                .oldStatus(event.getOldStatus())
                .newStatus(event.getNewStatus())
                .timestamp(LocalDateTime.now())
                .build();

        log.info("Task status changed: {}", audit.toString());
        auditRepository.save(audit);
    }

    @EventListener
    public void onTaskDeleted(TaskDeletedEvent event) {
        TaskAudit audit = TaskAudit.builder()
                .taskId(event.getTask().getId())
                .action("DELETED")
                .timestamp(LocalDateTime.now())
                .build();

        log.info("Task deleted: {}", audit.toString());
        auditRepository.save(audit);
    }
}
