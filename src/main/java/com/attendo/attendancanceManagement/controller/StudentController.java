package com.attendo.attendancanceManagement.controller;

import com.attendo.attendancanceManagement.dto.update.StudentProfileUpdateDto;
import com.attendo.attendancanceManagement.dto.request.StudentRequest;
import com.attendo.attendancanceManagement.dto.response.StudentResponse;
import com.attendo.attendancanceManagement.dto.update.UpdatePassword;
import com.attendo.attendancanceManagement.services.StudentRegistrationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/student")
public class StudentController {
    private final StudentRegistrationService studentRegistrationService;
    @PostMapping("/register")
    public ResponseEntity<String> registerStudent(@Valid @RequestBody StudentRequest studentRequest)
    {
     String response= studentRegistrationService.registerStudent(studentRequest);
      return ResponseEntity.ok(response);
    }
    @GetMapping("/profile/{id}")
    public StudentResponse viewStudentProfile(@PathVariable Long id)
    {
        return studentRegistrationService.viewStudentProfile(id);
    }
    @PatchMapping("/update/{studentId}")
    public String updateStudentProfile(@PathVariable Long studentId,@Valid @RequestBody StudentProfileUpdateDto studentRequest)
    {
      return studentRegistrationService.updateProfile(studentId,studentRequest);
    }
    @PutMapping("/updatepass")
    public String updateStudentPassword(@Valid @RequestBody UpdatePassword password)
    {
        return studentRegistrationService.updateStudentPassword(password);

    }
    @DeleteMapping("/delete/{studentId}")
    public String deleteStudentProfile(@PathVariable Long studentId)
    {
        return studentRegistrationService.deleteProfile(studentId);

    }


}

