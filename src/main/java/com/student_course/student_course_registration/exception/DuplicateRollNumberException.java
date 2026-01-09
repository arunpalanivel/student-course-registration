package com.student_course.student_course_registration.exception;

public class DuplicateRollNumberException extends RuntimeException{
    public DuplicateRollNumberException(String message){
        super(message);
    }
}
