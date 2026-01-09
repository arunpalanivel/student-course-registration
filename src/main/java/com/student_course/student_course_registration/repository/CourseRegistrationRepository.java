package com.student_course.student_course_registration.repository;

import com.student_course.student_course_registration.entity.CourseRegistration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRegistrationRepository extends JpaRepository<CourseRegistration, Long> {
    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);


    List<CourseRegistration> findByStudentId(Long studentId);
    List<CourseRegistration> findByCourseId(Long courseId);


}
