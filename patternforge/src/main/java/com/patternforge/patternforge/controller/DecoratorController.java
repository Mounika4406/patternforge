package com.patternforge.patternforge.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.patternforge.patternforge.service.DecoratorService;

@RestController
@RequestMapping("/api/widget")
public class DecoratorController {

    private final DecoratorService service;

    public DecoratorController(
            DecoratorService service) {

        this.service = service;
    }

    @GetMapping("/{id}/decorators")
    public List<String> getDecorators(
            @PathVariable String id) {

        return service.getDecorators(id);
    }

    @PostMapping("/{id}/decorators")
    public String addDecorator(
            @PathVariable String id,
            @RequestParam String type) {

        return service.addDecorator(
                id,
                type);
    }

    @DeleteMapping(
            "/{id}/decorators/{decoratorType}")
    public String removeDecorator(
            @PathVariable String id,
            @PathVariable String decoratorType) {

        return service.removeDecorator(
                id,
                decoratorType);
    }

    @PutMapping("/{id}/decorators/reorder")
    public String reorderDecorators(
            @PathVariable String id,
            @RequestBody List<String> decorators) {

        return service.reorderDecorators(
                id,
                decorators);
    }
}