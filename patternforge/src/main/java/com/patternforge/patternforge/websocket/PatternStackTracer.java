package com.patternforge.patternforge.websocket;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class PatternStackTracer {

    private final SimpMessagingTemplate template;

    public PatternStackTracer(
            SimpMessagingTemplate template) {

        this.template = template;
    }

    public void trace(
            String className,
            String methodName) {

        template.convertAndSend(
                "/topic/call-chain",
                new CallChainEvent(
                        className,
                        methodName));
    }
}