package com.patternforge.patternforge.facade;

import org.springframework.stereotype.Service;

@Service
public class DashboardManager {

    private final LayoutEngine layoutEngine;
    private final ThemeEngine themeEngine;
    private final WidgetRegistry widgetRegistry;
    private final RenderEngine renderEngine;

    public DashboardManager(
            LayoutEngine layoutEngine,
            ThemeEngine themeEngine,
            WidgetRegistry widgetRegistry,
            RenderEngine renderEngine) {

        this.layoutEngine = layoutEngine;
        this.themeEngine = themeEngine;
        this.widgetRegistry = widgetRegistry;
        this.renderEngine = renderEngine;
    }

    public String createDashboard() {

        return layoutEngine.calculateGrid()
                + "\n"
                + themeEngine.applyTheme()
                + "\n"
                + widgetRegistry.registerWidgets()
                + "\n"
                + renderEngine.renderDashboard();
    }
}