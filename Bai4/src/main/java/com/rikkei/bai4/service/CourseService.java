package com.rikkei.bai4.service;

import com.rikkei.bai4.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    public String getCourseDetails(Long courseId) {
        // Giả lập logic kiểm tra: Nếu id không tồn tại thì ném lỗi
        if (courseId == 999) {
            throw new ResourceNotFoundException("Không tìm thấy khóa học với ID: " + courseId);
        }
        return "Thông tin khóa học Java nâng cao";
    }
}