package com.student_course.student_course_registration.entity;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(uniqueConstraints = {
        @UniqueConstraint(columnNames = {"studentId","courseId"})
})
public class CourseRegistration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long studentId;

    @Column(nullable = false)
    private Long courseId;

    @Column(nullable = false)
    private LocalDateTime registeredAt;

    public CourseRegistration(){

    }


    public CourseRegistration(Long studentId, Long courseId) {
        this.studentId = studentId;
        this.courseId = courseId;

    }

    @PrePersist
    public void onRegister(){
        this.registeredAt = LocalDateTime.now();
    }


    public Long getId() {
        return id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public LocalDateTime getRegisteredAt() {
        return registeredAt;
    }
}
