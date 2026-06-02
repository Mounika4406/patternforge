package com.patternforge.patternforge.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.patternforge.patternforge.flyweight.StyleFactory;

@Service
public class FlyweightService {

    private final StyleFactory factory;

    public FlyweightService(
            StyleFactory factory) {

        this.factory = factory;
    }

    public String createStyle(
            String color) {

        factory.getStyle(color);

        return "Style Created : " + color;
    }

    public int getPoolSize() {

        return factory.getPoolSize();
    }

    public Map<String, Long> memoryEstimate(
            int count) {

        long withoutFlyweight =
                count * 100;

        long withFlyweight =
                100 + (count * 10);

        Map<String, Long> result =
                new HashMap<>();

        result.put(
                "withFlyweight",
                withFlyweight);

        result.put(
                "withoutFlyweight",
                withoutFlyweight);

        return result;
    }
}