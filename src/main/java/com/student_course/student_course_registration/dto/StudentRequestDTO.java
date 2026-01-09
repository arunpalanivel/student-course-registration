package com.student_course.student_course_registration.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class StudentRequestDTO {

    @NotBlank(message = "Roll number must not be blank")
    @Size(min = 11, max = 11, message = "Roll number must be exactly 11 characters (e.g., 2022BTCY001)")
    private String rollNumber;

    @NotBlank(message = "Student name must not be blank")
    @Size(min = 2,max = 50, message = "Student name must be between 2 and 50 characters")
    private String name;

    public StudentRequestDTO(){

    }
    public String getRollNumber() {
        return rollNumber;
    }

    public String getName() {
        return name;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public void setName(String name) {
        this.name = name;
    }
}
