package com.attendo.attendancanceManagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Subject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long subId;
    @Column(name = "Name")
    @NotBlank(message = "Subject name cannot be empty")
    private String subName;

    @ManyToOne
    @JoinColumn(name="sem_id")

    private SemesterEntity semester;
}
