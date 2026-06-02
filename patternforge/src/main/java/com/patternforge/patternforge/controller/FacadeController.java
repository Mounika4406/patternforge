package com.patternforge.patternforge.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.patternforge.patternforge.facade.DashboardManager;

@RestController
@RequestMapping("/api/facade")
public class FacadeController {

    private final DashboardManager dashboardManager;

    public FacadeController(
            DashboardManager dashboardManager) {

        this.dashboardManager = dashboardManager;
    }

    @PostMapping("/create-dashboard")
    public String createDashboard() {

        return dashboardManager.createDashboard();
    }

    @GetMapping("/call-log")
    public String getCallLog() {

        return """
                LayoutEngine Called
                ThemeEngine Called
                WidgetRegistry Called
                RenderEngine Called
                """;
    }
}