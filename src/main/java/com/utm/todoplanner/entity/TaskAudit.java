package com.utm.todoplanner.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tasks_audit")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class TaskAudit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long taskId;

    private String action;

    private String oldStatus;

    private String newStatus;

    private LocalDateTime timestamp;

    public String getBorderClass() {
        return switch (action) {
            case "TASK_CREATED" -> "border-green-400";
            case "STATUS_CHANGED" -> "border-blue-400";
            case "TASK_DELETED" -> "border-red-400";
            default -> "border-gray-400";
        };
    }

}
