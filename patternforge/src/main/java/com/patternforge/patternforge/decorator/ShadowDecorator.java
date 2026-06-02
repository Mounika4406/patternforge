package com.patternforge.patternforge.decorator;

import com.patternforge.patternforge.composite.DashboardComponent;

public class ShadowDecorator
        extends WidgetDecorator {

    public ShadowDecorator(
            DashboardComponent wrapped) {

        super(wrapped);
    }

    @Override
    public String render() {

        return super.render()
                + "\n[Shadow Applied]";
    }
}