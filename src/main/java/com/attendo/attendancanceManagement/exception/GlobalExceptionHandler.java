package com.attendo.attendancanceManagement.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.security.auth.Subject;

@RestControllerAdvice
public class GlobalExceptionHandler{
@ExceptionHandler(StudentNotFoundException.class)
    public String handleStudentNotFoundException()
    {
        return "Student not found";
    }
  @ExceptionHandler(SemesterNotFoundException.class)
    public String handleSemesterNotFoundException()
  {
      return "Semester not exists";
  }


}
