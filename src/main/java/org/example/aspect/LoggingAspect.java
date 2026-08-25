package org.example.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class LoggingAspect {
    @Before("cflow(execution(* org.example.service.Service.placeOrder(..))) && execution(* org.example..*.*(..)) && !within(LoggingAspect)")
    public void logBefore(JoinPoint joinPoint) {
        System.out.printf(
                "Logging before method '%s.%s' in control flow of placeOrder%n",
                joinPoint.getSignature().getDeclaringType().getSimpleName(),
                joinPoint.getSignature().getName()
        );
    }
}
