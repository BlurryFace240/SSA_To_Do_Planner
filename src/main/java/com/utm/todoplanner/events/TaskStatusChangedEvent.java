package com.utm.todoplanner.events;

import com.utm.todoplanner.entity.Task;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class TaskStatusChangedEvent extends ApplicationEvent {

    private final Task task;
    private final String oldStatus;
    private final String newStatus;

    public TaskStatusChangedEvent(Task task, String oldStatus, String newStatus) {
        super(task);
        this.task = task;
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
    }
}
