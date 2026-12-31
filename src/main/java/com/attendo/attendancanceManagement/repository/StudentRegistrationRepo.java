package com.attendo.attendancanceManagement.repository;

import com.attendo.attendancanceManagement.entity.StudentRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRegistrationRepo extends JpaRepository<StudentRegistration,Long> {
    Boolean existsByRollNumber(Integer roll);
}
