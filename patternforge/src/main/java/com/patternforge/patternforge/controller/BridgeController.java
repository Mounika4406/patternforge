package com.patternforge.patternforge.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.patternforge.patternforge.service.BridgeService;

@RestController
@RequestMapping("/api/bridge")
public class BridgeController {

    private final BridgeService service;

    public BridgeController(
            BridgeService service) {

        this.service = service;
    }

    @GetMapping("/html")
    public String html(
            @RequestParam String widget) {

        return service.renderHtml(widget);
    }

    @GetMapping("/json")
    public String json(
            @RequestParam String widget) {

        return service.renderJson(widget);
    }

    @GetMapping("/class-count")
    public Map<String, Integer> classCount() {

        Map<String, Integer> result =
                new HashMap<>();

        result.put("withBridge", 6);
        result.put("withoutBridge", 9);

        return result;
    }
}