package com.patternforge.patternforge.adapter;

public class LegacyGraphAdapter
        implements ChartWidget {

    private final LegacyGraphLib adaptee =
            new LegacyGraphLib();

    @Override
    public String render() {

        double[] data =
                {10.0, 20.0, 30.0};

        return adaptee.plot(data);
    }
}