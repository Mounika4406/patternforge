package com.patternforge.patternforge.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import com.patternforge.patternforge.websocket.PatternStackTracer;

@Aspect
@Component
public class LoggingAspect {

    private final PatternStackTracer tracer;

    public LoggingAspect(
            PatternStackTracer tracer) {

        this.tracer = tracer;
    }

    @Before(
        "execution(* com.patternforge.patternforge.controller..*(..))"
    )
    public void logMethodCall(
            JoinPoint joinPoint) {

        System.out.println(
                "AOP LOG: Calling method -> "
                + joinPoint.getSignature().getName());

        tracer.trace(
                joinPoint.getTarget()
                        .getClass()
                        .getSimpleName(),
                joinPoint.getSignature()
                        .getName());
    }
}