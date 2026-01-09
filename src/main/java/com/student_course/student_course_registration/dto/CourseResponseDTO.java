package com.student_course.student_course_registration.dto;

public class CourseResponseDTO {
    private Long id;
    private String courseCode;
    private String courseName;

    public CourseResponseDTO(){

    }

    public CourseResponseDTO(Long id, String courseCode, String courseName){
        this.id = id;
        this.courseCode = courseCode;
        this.courseName = courseName;
    }
    public Long getId() {
        return id;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }
}
