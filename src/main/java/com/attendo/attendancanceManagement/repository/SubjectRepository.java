package com.attendo.attendancanceManagement.repository;

import com.attendo.attendancanceManagement.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface SubjectRepository extends JpaRepository<Subject,Long> {


  boolean existsBySubNameIgnoreCaseAndSemesterSemNo(String subName,Long semNo);


    void deleteBySubName(String subjectName);

    List findAllBySemNo(Long semNo);
    void deleteBySubNameIgnoreCaseAndSemesterSemNo(String subName, Long semNo);
    Optional<Subject> findBySubNameIgnoreCaseAndSemesterSemNo(
            String subName, Long semNo);
}
