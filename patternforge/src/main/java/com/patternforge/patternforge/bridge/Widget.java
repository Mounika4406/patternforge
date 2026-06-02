package com.patternforge.patternforge.bridge;

public class Widget {

    private final Renderer renderer;

    public Widget(Renderer renderer) {

        this.renderer = renderer;
    }

    public String display(String widgetName) {

        return renderer.render(widgetName);
    }
}