package com.rikkei.bai3;

import com.rikkei.bai3.service.FintechTransactionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Bai3Application {

    public static void main(String[] args) {
        SpringApplication.run(Bai3Application.class, args);
    }

    @Bean
    public CommandLineRunner runTest(FintechTransactionService service) {
        return args -> {
            System.out.println("\n=== KỊCH BẢN 1: Xem số dư (Không cần OTP) ===");
            System.out.println("Kết quả: " + service.getBalance("VCB-12345"));

            System.out.println("\n=== KỊCH BẢN 2: Rút tiền nhưng dính bẫy dữ liệu (OTP trống) ===");
            try {
                service.withdraw(500000, "   "); // Truyền khoảng trắng
            } catch (Exception e) {
                System.out.println("Hệ thống chặn thành công -> " + e.getMessage());
            }

            System.out.println("\n=== KỊCH BẢN 3: Chuyển khoản nhưng nhập sai OTP ===");
            try {
                service.transfer("NguyenVanA", 2000000, "999999"); // Sai OTP
            } catch (Exception e) {
                System.out.println("Hệ thống chặn thành công -> " + e.getMessage());
            }

            System.out.println("\n=== KỊCH BẢN 4: Chuyển khoản với OTP hợp lệ ===");
            try {
                String successMsg = service.transfer("NguyenVanA", 2000000, "123456"); // Đúng OTP
                System.out.println("Kết quả hệ thống: " + successMsg);
            } catch (Exception e) {
                System.out.println("Lỗi không mong muốn: " + e.getMessage());
            }
        };
    }

}
