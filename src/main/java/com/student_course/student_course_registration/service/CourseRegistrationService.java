package com.student_course.student_course_registration.service;

import com.student_course.student_course_registration.dto.CourseRegistrationRequestDTO;
import com.student_course.student_course_registration.dto.CourseRegistrationResponseDTO;
import com.student_course.student_course_registration.entity.Course;
import com.student_course.student_course_registration.entity.CourseRegistration;
import com.student_course.student_course_registration.entity.Student;
import com.student_course.student_course_registration.exception.AlreadyRegisteredException;
import com.student_course.student_course_registration.exception.CourseNotFoundException;
import com.student_course.student_course_registration.exception.StudentNotFoundException;
import com.student_course.student_course_registration.repository.CourseRegistrationRepository;
import com.student_course.student_course_registration.repository.CourseRepository;
import com.student_course.student_course_registration.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CourseRegistrationService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final CourseRegistrationRepository courseRegistrationRepository;

    public CourseRegistrationService(
            CourseRegistrationRepository courseRegistrationRepository,
            StudentRepository studentRepository,
            CourseRepository courseRepository) {

        this.courseRegistrationRepository = courseRegistrationRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Transactional
    public CourseRegistrationResponseDTO registerStudentToCourse(
            CourseRegistrationRequestDTO request) {

        Student student = studentRepository.findByRollNumber(request.getRollNumber())
                .orElseThrow(() -> new StudentNotFoundException(
                        "Student with roll number " + request.getRollNumber() + " not found."
                ));

        Course course = courseRepository.findByCourseCode(request.getCourseCode())
                .orElseThrow(() -> new CourseNotFoundException(
                        "Course with code " + request.getCourseCode() + " not found."
                ));

        if (courseRegistrationRepository
                .existsByStudentIdAndCourseId(student.getId(), course.getId())) {

            throw new AlreadyRegisteredException(
                    "Student is already registered for this course."
            );
        }

        CourseRegistration registration =
                new CourseRegistration(student.getId(), course.getId());

        CourseRegistration saved = courseRegistrationRepository.save(registration);

        return new CourseRegistrationResponseDTO(
                saved.getId(),
                saved.getStudentId(),
                saved.getCourseId(),
                saved.getRegisteredAt()
        );
    }

    @Transactional(readOnly = true)
    public List<CourseRegistrationResponseDTO> getRegistrationsByStudent(
            String rollNumber) {

        Student student = studentRepository.findByRollNumber(rollNumber)
                .orElseThrow(() -> new StudentNotFoundException(
                        "Student with roll number " + rollNumber + " not found."
                ));

        return courseRegistrationRepository.findByStudentId(student.getId())
                .stream()
                .map(reg -> new CourseRegistrationResponseDTO(
                        reg.getId(),
                        reg.getStudentId(),
                        reg.getCourseId(),
                        reg.getRegisteredAt()
                ))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<CourseRegistrationResponseDTO> getRegistrationsByCourse(
            String courseCode) {

        Course course = courseRepository.findByCourseCode(courseCode)
                .orElseThrow(() -> new CourseNotFoundException(
                        "Course with code " + courseCode + " not found."
                ));

        return courseRegistrationRepository.findByCourseId(course.getId())
                .stream()
                .map(reg -> new CourseRegistrationResponseDTO(
                        reg.getId(),
                        reg.getStudentId(),
                        reg.getCourseId(),
                        reg.getRegisteredAt()
                ))
                .toList();
    }
}
