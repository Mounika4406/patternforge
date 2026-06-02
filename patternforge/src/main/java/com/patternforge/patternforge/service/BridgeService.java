package com.patternforge.patternforge.service;

import org.springframework.stereotype.Service;

import com.patternforge.patternforge.bridge.HtmlRenderer;
import com.patternforge.patternforge.bridge.JsonRenderer;
import com.patternforge.patternforge.bridge.Widget;

@Service
public class BridgeService {

    public String renderHtml(
            String widgetName) {

        Widget widget =
                new Widget(
                        new HtmlRenderer());

        return widget.display(widgetName);
    }

    public String renderJson(
            String widgetName) {

        Widget widget =
                new Widget(
                        new JsonRenderer());

        return widget.display(widgetName);
    }
}