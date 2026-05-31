package com.rikkei.bai4.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import java.util.Arrays;

@Aspect
@Component
public class ExceptionLoggingAspect {

    // Quét tất cả các hàm trong gói service khi có ngoại lệ ném ra
    @AfterThrowing(
            pointcut = "execution(* com.rikkei.bai4.service.*.*(..))",
            throwing = "exception"
    )
    public void logServiceException(JoinPoint joinPoint, Throwable exception) {
        String methodName = joinPoint.getSignature().getName();
        String args = Arrays.toString(joinPoint.getArgs());

        System.err.println("================ SYSTEM AUDIT LOG ================");
        System.err.println("CRITICAL: Phát hiện lỗi tại phương thức: " + methodName);
        System.err.println("Tham số đầu vào lúc lỗi: " + args);
        System.err.println("Chi tiết StackTrace nội bộ (Bảo mật): ");
        exception.printStackTrace(); // In đầy đủ dấu vết lỗi ra file log hệ thống
        System.err.println("==================================================");
    }
}