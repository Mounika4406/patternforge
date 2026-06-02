package com.patternforge.patternforge.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.patternforge.patternforge.service.AdapterService;

@RestController
@RequestMapping("/api/widget")
public class AdapterController {

    private final AdapterService service;

    public AdapterController(
            AdapterService service) {

        this.service = service;
    }

    @PostMapping("/chart")
    public String createChart(
            @RequestParam String id,
            @RequestParam String source) {

        return service.createChart(
                id,
                source);
    }

    @GetMapping("/{id}/adapter-trace")
    public String getTrace(
            @PathVariable String id) {

        return service.getTrace(id);
    }
}