package com.utm.todoplanner.controller;

import com.utm.todoplanner.entity.Task;
import com.utm.todoplanner.entity.TaskStatus;
import com.utm.todoplanner.events.TaskCreatedEvent;
import com.utm.todoplanner.events.TaskDeletedEvent;
import com.utm.todoplanner.events.TaskStatusChangedEvent;
import com.utm.todoplanner.service.TaskService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;
    private final ApplicationEventPublisher eventPublisher;

    public TaskController(TaskService taskService, ApplicationEventPublisher eventPublisher) {
        this.taskService = taskService;
        this.eventPublisher = eventPublisher;
    }

    @GetMapping
    public String board(Model model) {
        model.addAttribute("todoList", taskService.getTasksByStatus(TaskStatus.TODO));
        model.addAttribute("inProgressList", taskService.getTasksByStatus(TaskStatus.IN_PROGRESS));
        model.addAttribute("doneList", taskService.getTasksByStatus(TaskStatus.DONE));
        return "tasks"; // Trello-like board
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("task", new Task());
        model.addAttribute("statuses", TaskStatus.values());
        return "add-task";
    }

    @PostMapping
    public String createTask(@ModelAttribute Task task) {
        Task saved = taskService.createTask(task);
        eventPublisher.publishEvent(new TaskCreatedEvent(saved));
        return "redirect:/tasks";
    }

    @GetMapping("/move/{id}/{status}")
    public String moveTask(@PathVariable Long id, @PathVariable String status) {

        Task task = taskService.getTaskById(id);
        TaskStatus oldStatus = task.getStatus();

        TaskStatus newStatus;
        try {
            newStatus = TaskStatus.valueOf(status);
        } catch (IllegalArgumentException e) {
            newStatus = TaskStatus.TODO;
        }

        taskService.changeStatus(id, newStatus);

        // emit event
        eventPublisher.publishEvent(
                new TaskStatusChangedEvent(task, oldStatus.name(), newStatus.name())
        );

        return "redirect:/tasks";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Task t = taskService.getTaskById(id);
        model.addAttribute("task", t);
        model.addAttribute("statuses", TaskStatus.values());
        return "add-task";
    }

    @PostMapping("/update/{id}")
    public String updateTask(@PathVariable Long id, @ModelAttribute Task updated) {

        Task existing = taskService.getTaskById(id);

        TaskStatus oldStatus = existing.getStatus();
        TaskStatus newStatus = updated.getStatus();

        Task saved = taskService.updateTask(updated);

        // dacă s-a schimbat statusul → audit event
        if (oldStatus != newStatus) {
            eventPublisher.publishEvent(
                    new TaskStatusChangedEvent(saved, oldStatus.name(), newStatus.name())
            );
        }

        return "redirect:/tasks";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        eventPublisher.publishEvent(new TaskDeletedEvent(taskService.getTaskById(id)));
        taskService.deleteTask(id);
        return "redirect:/tasks";
    }
}
