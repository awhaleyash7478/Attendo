package com.attendo.attendancanceManagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;
@Data

@Table(
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"rollNumber", "currentYear"}
                )
        }
)
@Entity
public class StudentRegistration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;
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
    @NotNull(message = "roll number cannot be null")
   private Integer  rollNumber;
    @NotBlank(message = "Clg name cannot be blank")
private String collegeName;

    @NotBlank(message = "Department cannot be blank")
    private String department;
    @NotBlank(message = "Password cannot be blank")

    private String password;
@NotNull(message = "Year cannot be null")
@Min(1)
@Max(4)
    private Integer currentYear;
          @NotNull(message = "Creation date cannot be null")
     private LocalDateTime createdAt;
}
