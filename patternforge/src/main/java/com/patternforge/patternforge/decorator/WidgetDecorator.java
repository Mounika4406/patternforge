package com.patternforge.patternforge.decorator;

import com.patternforge.patternforge.composite.DashboardComponent;

public abstract class WidgetDecorator
        implements DashboardComponent {

    protected final DashboardComponent wrapped;

    public WidgetDecorator(
            DashboardComponent wrapped) {

        this.wrapped = wrapped;
    }

    @Override
    public String getId() {
        return wrapped.getId();
    }

    @Override
    public String render() {
        return wrapped.render();
    }
}