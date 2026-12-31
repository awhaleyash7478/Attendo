package com.attendo.attendancanceManagement.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler{
@ExceptionHandler(StudentNotFoundException.class)
    public String handleStudentNotFoundException()
    {
        return "Student not found";
    }

}
