package com.attendo.attendancanceManagement.repository;

import com.attendo.attendancanceManagement.entity.SemesterEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.lang.ScopedValue;
import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface SemesterRepository extends JpaRepository<SemesterEntity,Long> {
    boolean existsByStudentStudentRollNumberAndSemNo(Integer roll, Long semNo);

    boolean existsByStudentRollNumberAndSemEndDataGreaterThanEqual(
            Integer rollNumber,
            LocalDate newStartDate
    );

    boolean existsBySemNo(Long semNo);



   Long deleteBySemNo(Long semNo);

    SemesterEntity findBySemNo(Long semNo);
}
