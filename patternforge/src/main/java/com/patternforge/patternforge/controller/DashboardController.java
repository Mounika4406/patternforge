package com.patternforge.patternforge.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.patternforge.patternforge.service.DashboardTreeService;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardTreeService service;

    public DashboardController(DashboardTreeService service) {
        this.service = service;
    }

    @PostMapping("/container")
    public String createContainer(@RequestParam String id) {

        service.createContainer(id);

        return "Container Created : " + id;
    }

    @PostMapping("/widget")
    public String createWidget(@RequestParam String id) {

        service.createWidget(id);

        return "Widget Created : " + id;
    }

    @GetMapping("/tree")
    public Object getTree() {
        return service.getAllNodes();
    }

    @PostMapping("/render-all")
    public String renderAll() {
        return service.renderAll();
    }

    @PutMapping("/{containerId}/add/{childId}")
    public String addChild(
            @PathVariable String containerId,
            @PathVariable String childId) {

        return service.addChild(containerId, childId);
    }
}