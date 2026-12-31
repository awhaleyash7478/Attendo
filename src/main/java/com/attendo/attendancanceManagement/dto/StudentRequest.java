package com.attendo.attendancanceManagement.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class StudentRequest {


    @NotBlank(message = "Student name cannot be blank ")
    private String fullName;
    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Invalid email format")
    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.com$")
    private String  email;
    @Pattern(
            regexp = "^[6-9][0-9]{9}$",
            message = "Enter a valid Indian mobile number"
    )
    @NotBlank(message = "Phone number cannot be blank")
    private String phoneNo;
    @Positive(message = "Invalid roll no")
    @NotNull(message = "Roll no cannot be null")
    private Integer  rollNumber;
    @NotBlank(message = "Clg name cannot be blank")
    private String collegeName;
    @NotBlank(message = "Department cannot be blank")

    private String department;
    @NotNull(message = "Year cannot be null")
    @Min(1)
    @Max(4)
    private Integer currentYear;
    @NotBlank(message = "Password cannot be blank")
    @Size(min = 4,max=8,message ="Password must be between 4 and 8 characters" )

    private String password;

}
