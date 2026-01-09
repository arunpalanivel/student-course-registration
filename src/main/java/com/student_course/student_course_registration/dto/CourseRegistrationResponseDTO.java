package com.student_course.student_course_registration.dto;

import java.time.LocalDateTime;

public class CourseRegistrationResponseDTO {
    private Long id;
    private Long studentId;
    private Long courseId;
    private LocalDateTime registeredAt;

    public Long getId() {
        return id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public LocalDateTime getRegisteredAt() {
        return registeredAt;
    }

    public CourseRegistrationResponseDTO(){

    }

    public CourseRegistrationResponseDTO(Long id, Long studentId, Long courseId, LocalDateTime registeredAt) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.registeredAt = registeredAt;
    }
}
