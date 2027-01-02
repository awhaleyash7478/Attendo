package com.attendo.attendancanceManagement.controller;

import com.attendo.attendancanceManagement.dto.response.SemesterResponse;
import com.attendo.attendancanceManagement.dto.update.SemesterUpdate;
import com.attendo.attendancanceManagement.entity.SemesterEntity;
import com.attendo.attendancanceManagement.services.SemesterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/semester")
public class SemesterController {

    private final SemesterService semesterService;
@PostMapping
public ResponseEntity<String> createSem(@PathVariable Integer roll, @Valid @RequestBody SemesterEntity semesterEntity)
{
   String response= semesterService.createSemester(semesterEntity,roll);
  return ResponseEntity.ok(response);
}
@DeleteMapping("/delete/{semNo}")

public String deleteSemester(@PathVariable Long semNo)
{
    return semesterService.deleteSemester(semNo);
}
@PatchMapping("/update/{semNo}")
public String updateSemester(@PathVariable Long semNo, @RequestBody SemesterUpdate semesterUpdate)
{
    return semesterService.updateSemester(semNo,semesterUpdate);
}
public SemesterResponse viewSemByNo(@PathVariable Long semNo)
{
    return semesterService.viewSemesterByNo(semNo);
}
}
