package com.patternforge.patternforge.decorator;

import com.patternforge.patternforge.composite.DashboardComponent;

public class LoggingDecorator
        extends WidgetDecorator {

    public LoggingDecorator(
            DashboardComponent wrapped) {

        super(wrapped);
    }

    @Override
    public String render() {

        System.out.println(
                "Logging Decorator Executed");

        return super.render()
                + "\n[Logging Applied]";
    }
}