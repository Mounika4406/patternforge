package com.patternforge.patternforge.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuditController {

    @GetMapping("/api/audit-log")
    public List<String> auditLog() {

        return List.of(
                "Widget Rendered : "
                        + LocalDateTime.now());
    }
}