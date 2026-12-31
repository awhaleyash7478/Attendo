package com.attendo.attendancanceManagement.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Data;
@JsonPropertyOrder({
        "id",
        "fullName",
        "email",
        "phoneNo",
        "rollNumber",
        "collegeName",
        "department",
        "currentYear"
})

@Data
@Builder
public class StudentResponse {

     private Long id;
    private String fullName;


    private String  email;


    private String phoneNo;


    private Integer  rollNumber;

    private String collegeName;


    private String department;
    private Integer currentYear;


}
