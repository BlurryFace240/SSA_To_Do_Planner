package com.utm.todoplanner.controller;

import com.utm.todoplanner.entity.TaskAudit;
import com.utm.todoplanner.repository.TaskAuditRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class AuditController {

    private final TaskAuditRepository auditRepository;

    @GetMapping("/audit")
    public String listAudit(Model model) {
        List<TaskAudit> allLogs = auditRepository.findAll();

        model.addAttribute("taskCreated", allLogs.stream()
                .filter(log -> "TASK_CREATED".equals(log.getAction()))
                .toList());

        model.addAttribute("statusChanged", allLogs.stream()
                .filter(log -> "STATUS_CHANGED".equals(log.getAction()))
                .toList());

        model.addAttribute("deleted", allLogs.stream()
                .filter(log -> "DELETED".equals(log.getAction()))
                .toList());

        return "audit-kanban";
    }

}
