package com.patternforge.patternforge.decorator;

import com.patternforge.patternforge.composite.DashboardComponent;

public class BorderDecorator
        extends WidgetDecorator {

    public BorderDecorator(
            DashboardComponent wrapped) {

        super(wrapped);
    }

    @Override
    public String render() {

        return super.render()
                + "\n[Border Applied]";
    }
}