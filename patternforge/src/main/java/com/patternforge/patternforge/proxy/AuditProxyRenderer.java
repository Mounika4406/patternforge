package com.patternforge.patternforge.proxy;

public class AuditProxyRenderer
        implements DashboardRenderer {

    private final DashboardRenderer renderer;

    public AuditProxyRenderer() {

        this.renderer =
                new RealDashboardRenderer();
    }

    @Override
    public String render() {

        System.out.println(
                "Audit Log: Render Requested");

        return renderer.render();
    }
}