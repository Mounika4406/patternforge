package com.patternforge.patternforge.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.patternforge.patternforge.service.ProxyService;

@RestController
@RequestMapping("/api/proxy")
public class ProxyController {

    private final ProxyService service;

    public ProxyController(
            ProxyService service) {

        this.service = service;
    }

    @GetMapping("/render")
    public String render() {

        return service.renderDashboard();
    }
}