package com.patternforge.patternforge.service;

import org.springframework.stereotype.Service;

import com.patternforge.patternforge.proxy.AuditProxyRenderer;

@Service
public class ProxyService {

    public String renderDashboard() {

        AuditProxyRenderer proxy =
                new AuditProxyRenderer();

        return proxy.render();
    }
}