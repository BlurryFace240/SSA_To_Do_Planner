package com.utm.todoplanner.events;

import com.utm.todoplanner.entity.Task;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class TaskCreatedEvent extends ApplicationEvent {

    private final Task task;

    public TaskCreatedEvent(Task task) {
        super(task);
        this.task = task;
    }
}
