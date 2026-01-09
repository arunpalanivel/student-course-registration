package com.student_course.student_course_registration.service;


import com.student_course.student_course_registration.dto.CourseRequestDTO;
import com.student_course.student_course_registration.dto.CourseResponseDTO;
import com.student_course.student_course_registration.entity.Course;
import com.student_course.student_course_registration.exception.DuplicateCourseCodeException;
import com.student_course.student_course_registration.repository.CourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CourseService {
    private final CourseRepository  courseRepository;

    public CourseService(CourseRepository courseRepository){
        this.courseRepository = courseRepository;
    }


    @Transactional
    public CourseResponseDTO createCourse(CourseRequestDTO request){
        if(courseRepository.existsByCourseCode(request.getCourseCode())){
            throw new DuplicateCourseCodeException(
                    "Course Code " + request.getCourseCode() + " already exists."
            );
        }
        Course course = new Course(request.getCourseCode(), request.getCourseName());
        Course savedCourse = courseRepository.save(course);

        return new CourseResponseDTO(
                savedCourse.getId(),
                savedCourse.getCourseCode(),
                savedCourse.getCourseName()
        );
    }

    public List<CourseResponseDTO> getAllCourses(){
        return courseRepository.findAll().stream().map(course -> new CourseResponseDTO(
                course.getId(),
                course.getCourseCode(),
                course.getCourseName()
        )).toList();
    }

}
