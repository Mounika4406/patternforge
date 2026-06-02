package com.patternforge.patternforge.adapter;

import java.util.List;

public class OldChartAdapter
        implements ChartWidget {

    private final OldChartLib adaptee =
            new OldChartLib();

    @Override
    public String render() {

        return adaptee.drawChart(
                List.of(
                        10.0,
                        20.0,
                        30.0));
    }
}