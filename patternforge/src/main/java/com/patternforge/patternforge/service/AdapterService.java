package com.patternforge.patternforge.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.patternforge.patternforge.adapter.ChartWidget;
import com.patternforge.patternforge.adapter.LegacyGraphAdapter;
import com.patternforge.patternforge.adapter.OldChartAdapter;

@Service
public class AdapterService {

    private final Map<String, String> traces =
            new HashMap<>();

    public String createChart(
            String id,
            String source) {

        ChartWidget widget;

        switch (source.toLowerCase()) {

            case "legacy":
                widget = new LegacyGraphAdapter();

                traces.put(
                        id,
                        "Converted List<Double> -> double[] and called LegacyGraphLib.plot()");

                break;

            case "old":
                widget = new OldChartAdapter();

                traces.put(
                        id,
                        "Called OldChartLib.drawChart(List<Double>)");

                break;

            default:
                return "Unknown source";
        }

        return widget.render();
    }

    public String getTrace(String id) {

        return traces.getOrDefault(
                id,
                "No trace found");
    }
}