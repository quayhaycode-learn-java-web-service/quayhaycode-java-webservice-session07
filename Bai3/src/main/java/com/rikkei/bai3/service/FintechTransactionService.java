package com.rikkei.bai3.service;

import com.rikkei.bai3.annotation.RequiresOTP;
import org.springframework.stereotype.Service;

@Service
public class FintechTransactionService {

    // Giao dịch nhạy cảm: Đánh dấu cần OTP
    @RequiresOTP
    public String withdraw(double amount, String otp) {
        return "Rút tiền thành công số tiền: " + amount;
    }

    // Giao dịch nhạy cảm: Đánh dấu cần OTP
    @RequiresOTP
    public String transfer(String toUser, double amount, String otp) {
        return "Chuyển khoản thành công " + amount + " tới user " + toUser;
    }

    // Giao dịch thông thường: KHÔNG đánh dấu @RequiresOTP -> Sẽ không bị check
    public String getBalance(String accountNumber) {
        return "Số dư hiện tại của tài khoản " + accountNumber + " là: 50,000,000 VND";
    }
}