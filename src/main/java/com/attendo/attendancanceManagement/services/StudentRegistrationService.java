package com.attendo.attendancanceManagement.services;

import com.attendo.attendancanceManagement.dto.StudentProfileUpdateDto;
import com.attendo.attendancanceManagement.dto.StudentRequest;
import com.attendo.attendancanceManagement.dto.StudentResponse;
import com.attendo.attendancanceManagement.dto.UpdatePassword;
import com.attendo.attendancanceManagement.entity.StudentRegistration;
import com.attendo.attendancanceManagement.exception.StudentNotFoundException;
import com.attendo.attendancanceManagement.repository.StudentRegistrationRepo;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class StudentRegistrationService {

    private final StudentRegistrationRepo studentRegistrationrepo;
private final PasswordEncoder passwordEncoder;
    public String registerStudent(StudentRequest studentRequest)
    {
        if(studentRegistrationrepo.existsByRollNumber(studentRequest.getRollNumber()))
        {
            return "Account already exists";
        }else
        {
            StudentRegistration studentRegistration=new StudentRegistration();
            studentRegistration.setFullName(studentRequest.getFullName());
            studentRegistration.setCollegeName(studentRequest.getCollegeName());
            studentRegistration.setDepartment(studentRequest.getDepartment());
            studentRegistration.setCurrentYear(studentRequest.getCurrentYear());
            studentRegistration.setEmail(studentRequest.getEmail());
            studentRegistration.setCreatedAt(LocalDateTime.now());
            studentRegistration.setRollNumber(studentRequest.getRollNumber());
            studentRegistration.setPassword(passwordEncoder.encode(studentRequest.getPassword()));

            studentRegistration.setPhoneNo(studentRequest.getPhoneNo());

            studentRegistrationrepo.save(studentRegistration);
            return "Student registered Successfully";
        }
    }
    public StudentResponse viewStudentProfile(Long studentId)
    {
        StudentRegistration registration=studentRegistrationrepo.findById(studentId).orElseThrow(()->new StudentNotFoundException());
       return StudentResponse.builder()
                .fullName(registration.getFullName()).email(registration.getEmail()).phoneNo(registration.getPhoneNo()).rollNumber(registration.getRollNumber()).collegeName(registration.getCollegeName()).department(registration.getDepartment()).currentYear(registration.getCurrentYear())
               .id(registration.getStudentId()).build();


    }
    public String updateProfile(Long studentId, StudentProfileUpdateDto studentRequest)
    {
       StudentRegistration studentRegistration= studentRegistrationrepo.findById(studentId).orElseThrow(()->new StudentNotFoundException());
        if(studentRequest.getFullName()!=null)
        {
            studentRegistration.setFullName(studentRequest.getFullName());


        }else if(studentRequest.getCollegeName()!=null)
        {
            studentRegistration.setCollegeName(studentRequest.getCollegeName());
        }else if(studentRequest.getDepartment()!=null)
        {
            studentRegistration.setDepartment(studentRequest.getDepartment());
        }else if(studentRequest.getCurrentYear()!=null)
        {
            studentRegistration.setCurrentYear(studentRequest.getCurrentYear());
        }else if(studentRequest.getEmail()!=null)
        {
            studentRegistration.setEmail(studentRequest.getEmail());
        }else if(studentRequest.getPhoneNo()!=null)
        {
            studentRegistration.setPhoneNo(studentRequest.getPhoneNo());
        }else if(studentRequest.getRollNumber()!=null)
        {
            studentRegistration.setRollNumber(studentRequest.getRollNumber());

        }
        studentRegistrationrepo.save(studentRegistration);

        return "Profile updated successfully";
    }

    public String deleteProfile(Long studentId)
    {
        if(studentRegistrationrepo.existsById(studentId))
        {
            studentRegistrationrepo.deleteById(studentId);
            return "Student deleted successfully";

        }

        else
        {
            throw new StudentNotFoundException();
        }

    }
    public String updateStudentPassword(UpdatePassword  password)
    {
        StudentRegistration studentRegistration=studentRegistrationrepo.findById(password.getId()).orElseThrow(()->new StudentNotFoundException());
        if(passwordEncoder.matches(password.getOldPass(),studentRegistration.getPassword())) {
            studentRegistration.setPassword(passwordEncoder.encode(password.getNewPass()));
            studentRegistrationrepo.save(studentRegistration);
            return "Password updated Successfully";
        }else
        {
            return "Incorrect Password";
        }
    }


}
