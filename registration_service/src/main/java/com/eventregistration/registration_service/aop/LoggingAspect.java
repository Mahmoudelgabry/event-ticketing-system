package com.eventregistration.registration_service.aop;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    // ⏱ Logging لأي ميثود في الـ service أو controller
    @Around("execution(* com.eventregistration.registration_service.service..*(..)) || execution(* com.eventregistration.registration_service.controller..*(..))")
    public Object logMethodExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed(); // 🧠 نفذ الميثود

        long duration = System.currentTimeMillis() - startTime;

        logger.info("✅ Method {} executed successfully in {} ms",
                joinPoint.getSignature().getName(),
                duration);

        return result;
    }
}