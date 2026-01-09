package com.student_course.student_course_registration.repository;

import com.student_course.student_course_registration.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    boolean existsByRollNumber(String rollNumber);
    Optional<Student> findByRollNumber(String rollNumber);

}
