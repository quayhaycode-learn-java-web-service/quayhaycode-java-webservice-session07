package com.rikkei.bai4.exception;

import com.rikkei.bai4.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Chặn bắt lỗi ResourceNotFoundException để biến đổi cấu trúc JSON trả về client
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException ex) {

        // Tạo cấu trúc JSON sạch, tuyệt đối không chứa StackTrace rò rỉ mã nguồn
        ErrorResponse error = new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                "Không tìm thấy"
        );

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
}