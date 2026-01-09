package com.student_course.student_course_registration.repository;

import com.student_course.student_course_registration.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long> {
    boolean existsByCourseCode(String courseCode);


    Optional<Course> findByCourseCode(String courseCode);
}
