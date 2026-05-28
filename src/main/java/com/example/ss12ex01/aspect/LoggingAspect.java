package com.example.ss12ex01.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    
    @Before("execution(* com.example.ss12ex01.controller.BookController.*(..))")
    public void logBeforeControllerMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        log.info(">>>> [AOP @Before] Executing controller method: {} | Arguments: {}", methodName, Arrays.toString(args));
    }

    
    @AfterReturning(pointcut = "execution(* com.example.ss12ex01.service.BookService.*(..))", returning = "result")
    public void logAfterReturningServiceMethod(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        log.info("<<<< [AOP @AfterReturning] Service method finished: {} | Return Value: {}", methodName, result);
    }

    
    @Around("execution(* com.example.ss12ex01.controller.BookController.*(..))")
    public Object logAroundControllerMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        String methodName = joinPoint.getSignature().getName();
        
        try {
            return joinPoint.proceed();
        } finally {
            long elapsedTime = System.currentTimeMillis() - startTime;
            log.info("==== [AOP @Around] Controller method execution time: {} | Elapsed Time: {} ms", methodName, elapsedTime);
        }
    }
}
