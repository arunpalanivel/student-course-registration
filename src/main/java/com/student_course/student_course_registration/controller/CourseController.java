package com.student_course.student_course_registration.controller;

import com.student_course.student_course_registration.dto.CourseRequestDTO;
import com.student_course.student_course_registration.dto.CourseResponseDTO;
import com.student_course.student_course_registration.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {
    private final CourseService courseService;


    public CourseController(CourseService courseService){
        this.courseService = courseService;
    }

    @PostMapping
    public CourseResponseDTO createCourse(@Valid @RequestBody CourseRequestDTO request){
        return courseService.createCourse(request);
    }

    @GetMapping
    public List<CourseResponseDTO> getAllCourses(){
        return courseService.getAllCourses();
    }

}
