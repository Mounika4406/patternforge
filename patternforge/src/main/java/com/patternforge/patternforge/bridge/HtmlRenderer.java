package com.patternforge.patternforge.bridge;

public class HtmlRenderer implements Renderer {

    @Override
    public String render(String widgetName) {

        return "<div>" + widgetName + "</div>";
    }
}