package com.utm.todoplanner.events;

import com.utm.todoplanner.entity.Task;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class TaskDeletedEvent extends ApplicationEvent {

    private final Task task;

    public TaskDeletedEvent(Task task) {
        super(task);
        this.task = task;
    }
}
