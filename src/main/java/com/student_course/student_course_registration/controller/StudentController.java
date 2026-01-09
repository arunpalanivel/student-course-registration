package com.student_course.student_course_registration.controller;

import com.student_course.student_course_registration.dto.StudentRequestDTO;
import com.student_course.student_course_registration.dto.StudentResponseDTO;
import com.student_course.student_course_registration.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping
    public StudentResponseDTO createStudent(@Valid @RequestBody StudentRequestDTO request){
        return studentService.createStudent(request);
    }

    @GetMapping
    public List<StudentResponseDTO> getAllStudents(){
        return studentService.getAllStudents();
    }


}
