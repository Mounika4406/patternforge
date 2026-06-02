package com.patternforge.patternforge.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class DecoratorService {

    private final Map<String, List<String>> widgetDecorators =
            new HashMap<>();

    public List<String> getDecorators(String widgetId) {

        return widgetDecorators.getOrDefault(
                widgetId,
                new ArrayList<>());
    }

    public String addDecorator(
            String widgetId,
            String decoratorType) {

        widgetDecorators
                .computeIfAbsent(
                        widgetId,
                        k -> new ArrayList<>())
                .add(decoratorType);

        return "Decorator Added";
    }

    public String removeDecorator(
            String widgetId,
            String decoratorType) {

        List<String> decorators =
                widgetDecorators.get(widgetId);

        if (decorators == null) {
            return "Widget not found";
        }

        decorators.remove(decoratorType);

        return "Decorator Removed";
    }

    public String reorderDecorators(
            String widgetId,
            List<String> decorators) {

        widgetDecorators.put(
                widgetId,
                decorators);

        return "Decorator Order Updated";
    }
}