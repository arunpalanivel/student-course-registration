package com.student_course.student_course_registration.controller;


import com.student_course.student_course_registration.dto.CourseRegistrationRequestDTO;
import com.student_course.student_course_registration.dto.CourseRegistrationResponseDTO;
import com.student_course.student_course_registration.service.CourseRegistrationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/registrations")
public class CourseRegistrationController {
    private final CourseRegistrationService courseRegistrationService;

    public CourseRegistrationController(CourseRegistrationService courseRegistrationService) {
        this.courseRegistrationService = courseRegistrationService;
    }

    @PostMapping
    public CourseRegistrationResponseDTO createRegistration(@Valid @RequestBody CourseRegistrationRequestDTO request){
        return courseRegistrationService.registerStudentToCourse(request);
    }
    @GetMapping("/student/{rollNumber}")
    public List<CourseRegistrationResponseDTO> getByStudent(
            @PathVariable String rollNumber) {

        return courseRegistrationService.getRegistrationsByStudent(rollNumber);
    }

    @GetMapping("/course/{courseCode}")
    public List<CourseRegistrationResponseDTO> getByCourse(
            @PathVariable String courseCode) {

        return courseRegistrationService.getRegistrationsByCourse(courseCode);
    }


}
