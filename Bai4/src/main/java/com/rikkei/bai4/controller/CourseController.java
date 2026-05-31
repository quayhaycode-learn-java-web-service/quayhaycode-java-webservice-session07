package com.rikkei.bai4.controller;

import com.rikkei.bai4.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping("/api/courses/{id}")
    public String getCourse(@PathVariable Long id) {
        return courseService.getCourseDetails(id);
    }
}