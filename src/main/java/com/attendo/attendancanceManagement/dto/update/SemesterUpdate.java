package com.attendo.attendancanceManagement.dto.update;

import lombok.Data;

import java.time.LocalDate;
@Data
public class SemesterUpdate {
    private Long semNo;


    private LocalDate semStartDate;

    private LocalDate semEndData;
}
