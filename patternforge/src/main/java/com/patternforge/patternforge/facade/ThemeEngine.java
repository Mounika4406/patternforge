package com.patternforge.patternforge.facade;

import org.springframework.stereotype.Service;

@Service
public class ThemeEngine {

    public String applyTheme() {
        return "Theme Applied";
    }
}