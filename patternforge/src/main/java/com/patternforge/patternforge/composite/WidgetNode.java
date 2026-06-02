package com.patternforge.patternforge.composite;

public class WidgetNode implements DashboardComponent {

    private final String id;

    public WidgetNode(String id) {
        this.id = id;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String render() {
        return "Widget : " + id;
    }
}