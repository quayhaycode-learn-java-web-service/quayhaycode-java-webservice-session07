package com.rikkei.bai2.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect

@Component

public class SecurityAspect {

    private String currentUserRole = "VIP"; // Giả lập user chỉ là VIP



    @Before("execution(* com.rikkei.bai2.service.ProductService.add*(..))")

    public void verifyUser(JoinPoint joinPoint) {
String methodName = joinPoint.getSignature().getName();
        if (!"ADMIN".equals(currentUserRole)) {

            // LỖI LOGIC: Chỉ in cảnh báo, không chặt đứt luồng chạy!
            System.out.println("!! TRUY CẬP BỊ TỪ CHỐI !! User không có quyền.");
            throw new SecurityException("Access Denied: Bạn không có quyền thực hiện hành động này!");
        }
        System.out.println("Xác thực thành công. ADMIN đang truy cập hàm: " + methodName);

    }

}