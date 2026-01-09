package com.student_course.student_course_registration.service;

import com.student_course.student_course_registration.dto.StudentRequestDTO;
import com.student_course.student_course_registration.dto.StudentResponseDTO;
import com.student_course.student_course_registration.entity.Student;
import com.student_course.student_course_registration.exception.DuplicateRollNumberException;
import com.student_course.student_course_registration.repository.StudentRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    @Transactional
    public StudentResponseDTO createStudent(StudentRequestDTO request){
        if(studentRepository.existsByRollNumber(request.getRollNumber())){
            throw new DuplicateRollNumberException(
                    "Student roll number " + request.getRollNumber() + " already exists."
            );
        }

        Student student = new Student(request.getRollNumber(), request.getName());
        Student saveStudent = studentRepository.save(student);

        return new StudentResponseDTO(saveStudent.getId(),
                saveStudent.getRollNumber(),
                saveStudent.getName());

    }

    public List<StudentResponseDTO> getAllStudents(){
        return studentRepository.findAll().stream().map(student -> new StudentResponseDTO(
                student.getId(),
                student.getRollNumber(),
                student.getName()
        )).toList();
    }


}
