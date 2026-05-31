package com.rikkei.bai3.aspect;

import com.rikkei.bai3.annotation.RequiresOTP;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpVerificationAspect {

    // Pointcut quét tất cả các phương thức được đánh dấu bằng @RequiresOTP
    @Around("@annotation(requiresOTPAnnotation)")
    public Object verifyOtpContext(ProceedingJoinPoint joinPoint, RequiresOTP requiresOTPAnnotation) throws Throwable {

        // 1. Dùng Reflection để tìm vị trí của tham số mang tên "otp" trong hàm
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String[] parameterNames = signature.getParameterNames();
        Object[] args = joinPoint.getArgs();

        String otpValue = null;
        int otpIndex = -1;

        for (int i = 0; i < parameterNames.length; i++) {
            if ("otp".equals(parameterNames[i])) {
                otpIndex = i;
                break;
            }
        }

        // Nếu tìm thấy tham số otp, tiến hành lấy giá trị của nó
        if (otpIndex != -1 && args[otpIndex] != null) {
            otpValue = args[otpIndex].toString();
        }

        // 2. XỬ LÝ BẪY DỮ LIỆU: Kiểm tra OTP bị null hoặc chuỗi rỗng
        if (otpValue == null || otpValue.trim().isEmpty()) {
            throw new IllegalArgumentException("LỖI BẢO MẬT: Giao dịch thất bại! Mã OTP không được để trống.");
        }

        // 3. GIẢ LẬP KIỂM TRA OTP (Ví dụ hệ thống mặc định OTP đúng là "123456")
        String mockValidOtp = "123456";
        if (!mockValidOtp.equals(otpValue)) {
            throw new SecurityException("LỖI XÁC THỰC: Giao dịch bị từ chối do Sai mã OTP!");
        }

        // 4. Vượt qua mọi chốt chặn an toàn -> Cho phép hàm nghiệp vụ gốc chạy
        return joinPoint.proceed();
    }
}