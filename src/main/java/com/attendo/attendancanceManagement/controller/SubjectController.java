package com.attendo.attendancanceManagement.controller;

import com.attendo.attendancanceManagement.entity.Subject;
import com.attendo.attendancanceManagement.services.SubjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subject")
@RequiredArgsConstructor
public class SubjectController {

    private final SubjectService subjectService;
    @PostMapping("/{semNo}")
    public String addSubject(@Valid@RequestBody Subject subject, @PathVariable Long semNo)
    {
        return subjectService.addSubject(subject,semNo);
    }
    @GetMapping("/{semNo}")
    public List<Subject> viewAllSubjects(@PathVariable Long semNo)
    {
        return subjectService.viewAllSubject(semNo);

    }
    @GetMapping("/get/{subName}/{semNo}")
    public Subject viewSpecificSubject(@PathVariable String subName,@PathVariable Long semNo)
    {
        return subjectService.viewSpecificSubject(subName,semNo);
    }
    @DeleteMapping("/delete/{subName}/{semNo}")

    public String deleteSubject(@PathVariable String subName,@PathVariable Long semNo)
    {
        return subjectService.deleteSubject(subName,semNo);
    }
    @PatchMapping("/update/{subName}/{semNo}")

    public String updateSubject(@PathVariable String subName,@PathVariable Long semNo)
    {
        return subjectService.deleteSubject(subName,semNo);
    }
}
