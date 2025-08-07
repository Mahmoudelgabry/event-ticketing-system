package com.eventregistration.registration_service.aop;

import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionHandlingAspect {

    private static final Logger logger = LoggerFactory.getLogger(ExceptionHandlingAspect.class);

    // Pointcut يستهدف كل الميثودات داخل الـ controller و service
    @Pointcut("execution(* com.eventregistration.registration_service.controller..*(..)) || execution(* com.eventregistration.registration_service.service..*(..))")
    public void applicationMethods() {
        // تعريف النقطة المستهدفة
    }

    // تنفيذ الكود في حال حدوث استثناء
    @AfterThrowing(pointcut = "applicationMethods()", throwing = "ex")
    public void logException(org.aspectj.lang.JoinPoint joinPoint, Exception ex) {
        logger.error("Exception in method: {} - Type: {} - Message: {}",
                     joinPoint.getSignature().getName(),
                     ex.getClass().getSimpleName(),
                     ex.getMessage());
    }
    
}
