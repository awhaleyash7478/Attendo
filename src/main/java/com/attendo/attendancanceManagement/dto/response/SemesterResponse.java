package com.attendo.attendancanceManagement.dto.response;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SemesterResponse {
    private Long semId;
    private Long semNo;


    private LocalDate semStartDate;


    private LocalDate semEndData;

    private List<String> subjectList;


}
