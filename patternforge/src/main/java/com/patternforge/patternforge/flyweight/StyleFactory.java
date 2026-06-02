package com.patternforge.patternforge.flyweight;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Component;

@Component
public class StyleFactory {

    private final Map<String, WidgetStyle> cache =
            new HashMap<>();

    public WidgetStyle getStyle(String color) {

        return cache.computeIfAbsent(
                color,
                WidgetStyle::new);
    }

    public int getPoolSize() {
        return cache.size();
    }
}