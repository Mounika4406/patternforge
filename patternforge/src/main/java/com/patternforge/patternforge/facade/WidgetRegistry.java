package com.patternforge.patternforge.facade;

import org.springframework.stereotype.Service;

@Service
public class WidgetRegistry {

    public String registerWidgets() {
        return "Widgets Registered";
    }
}