package com.attendo.attendancanceManagement.dto.update;

import lombok.Data;

@Data
public class StudentProfileUpdateDto {

    private String fullName;


    private String  email;


    private String phoneNo;


    private Integer  rollNumber;

    private String collegeName;


    private String department;
    private Integer currentYear;
}
