package com.student_course.student_course_registration.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CourseRegistrationRequestDTO {

    @NotBlank(message = "Roll number must not be blank")
    @Size(min = 11, max = 11, message = "Roll number must be exactly 11 characters")
    private String rollNumber;

    @NotBlank(message = "Course code must not be blank")
    @Size(min = 9, max = 9, message = "Course code must be exactly 9 characters")
    private String courseCode;

    public CourseRegistrationRequestDTO() {
    }

    public CourseRegistrationRequestDTO(String rollNumber, String courseCode) {
        this.rollNumber = rollNumber;
        this.courseCode = courseCode;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }
}
