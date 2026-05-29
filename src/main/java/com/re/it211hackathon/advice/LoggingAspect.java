package com.re.it211hackathon.advice;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Pointcut("execution(* com.re.it211hackathon.service.impl.*.*(..))")
    public void medicationWriteMethods() {}

    @Before("medicationWriteMethods()")
    public void logBeforeMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        logger.info("AOP LOG: Có luồng dữ liệu chuẩn bị gọi vào hệ thống tại Method: {}", methodName);
    }
}

