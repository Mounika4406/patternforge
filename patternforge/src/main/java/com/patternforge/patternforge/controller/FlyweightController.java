package com.patternforge.patternforge.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.patternforge.patternforge.service.FlyweightService;

@RestController
@RequestMapping("/api/flyweight")
public class FlyweightController {

    private final FlyweightService service;

    public FlyweightController(
            FlyweightService service) {

        this.service = service;
    }

    @PostMapping("/style")
    public String createStyle(
            @RequestParam String color) {

        return service.createStyle(color);
    }

    @GetMapping("/pool-size")
    public int poolSize() {

        return service.getPoolSize();
    }

    @GetMapping("/memory-estimate")
    public Map<String, Long> estimate(
            @RequestParam int count) {

        return service.memoryEstimate(count);
    }
}