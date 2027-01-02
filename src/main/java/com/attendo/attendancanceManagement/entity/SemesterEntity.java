package com.attendo.attendancanceManagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
public class SemesterEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long semId;
    private Long semNo;
    @Column(name = "start_data")
@NotNull(message = "Date cannot be null")
    private LocalDate semStartDate;
    @Column(name = "end_date")
    @NotNull(message = "Date cannot be null")
    private LocalDate semEndData;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private StudentRegistration student;

    @OneToMany(mappedBy = "semester",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Subject> subjects;



}
