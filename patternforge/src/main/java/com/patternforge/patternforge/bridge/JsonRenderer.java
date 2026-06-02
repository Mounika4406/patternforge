package com.patternforge.patternforge.bridge;

public class JsonRenderer implements Renderer {

    @Override
    public String render(String widgetName) {

        return "{\"widget\":\"" +
                widgetName +
                "\"}";
    }
}