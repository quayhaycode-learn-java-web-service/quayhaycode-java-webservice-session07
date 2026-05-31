package com.example.demo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Before;

public class PerformanceAspect {

    // 1. Logging Advice: Run BEFORE calling functions in the service package
    @Before("execution(* com.re.session07.service.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("[LOG] Chuẩn bị chạy hàm: " + methodName);
    }

    // 2. Performance Advice: Measure the runtime of functions with @TrackTime
// @annotation: Use Custom Annotation as a PointCut
    @Around("@annotation(com.re.session07.annotation.TrackTime)")
    public Object measureTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long time = System.currentTimeMillis() - start;
        System.out.println("Hàm " + joinPoint.getSignature().getName()
                + " chạy mất: " + time + " ms");

        return result;
    }
}