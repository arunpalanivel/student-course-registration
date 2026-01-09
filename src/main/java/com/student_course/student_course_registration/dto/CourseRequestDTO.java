package com.student_course.student_course_registration.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CourseRequestDTO {

    @NotBlank(message = "Course code must not be blank")
    @Size(min = 9, max = 9, message = "Course code must be exactly 9 characters")
    private String courseCode;

    @NotBlank(message = "Course name must not be blank")
    @Size(min = 2, max = 50, message = "Course name must be between 2 and 50 characters")
    private String courseName;

    public CourseRequestDTO() {
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
}
