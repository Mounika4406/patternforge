package com.patternforge.patternforge.facade;

import org.springframework.stereotype.Service;

@Service
public class RenderEngine {

    public String renderDashboard() {
        return "Dashboard Rendered";
    }
}