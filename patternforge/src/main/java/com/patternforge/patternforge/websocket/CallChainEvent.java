package com.patternforge.patternforge.websocket;

public record CallChainEvent(
        String className,
        String methodName) {
}