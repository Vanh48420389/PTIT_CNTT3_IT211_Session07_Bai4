package org.example.it211_session07_bai4.service;

import org.example.it211_session07_bai4.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    public Object getCourseById(String courseId) {
        boolean notFound = true;
        if (notFound) {
            throw new ResourceNotFoundException("Tài nguyên khóa học không tồn tại: " + courseId);
        }
        return new Object();
    }
}