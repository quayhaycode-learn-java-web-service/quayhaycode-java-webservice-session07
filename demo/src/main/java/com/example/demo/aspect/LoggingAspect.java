package com.example.demo.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.example.demo.service.UserService.deleteUser(..))")
     public void logBeforeDelete() {
     System.out.println("--> AOP LOG: The system is preparing to call the delete user function. ");
     }

     @Around("execution(* com.example.demo.service.*.*(..))")
     public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
     long startTime = System.currentTimeMillis();

     Object result = joinPoint.proceed();

     long timeTaken = System.currentTimeMillis() - startTime;
      System.out.println("--> AOP LOG: Method [" + joinPoint.getSignature().getName() + "] ran away" + timeTaken + "ms");
     return result;
     }
}
