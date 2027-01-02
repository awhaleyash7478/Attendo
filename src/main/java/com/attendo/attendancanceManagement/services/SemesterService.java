package com.attendo.attendancanceManagement.services;

import com.attendo.attendancanceManagement.dto.response.SemesterResponse;
import com.attendo.attendancanceManagement.dto.update.SemesterUpdate;
import com.attendo.attendancanceManagement.entity.SemesterEntity;
import com.attendo.attendancanceManagement.entity.Subject;
import com.attendo.attendancanceManagement.exception.SemesterNotFoundException;
import com.attendo.attendancanceManagement.repository.SemesterRepository;
import com.attendo.attendancanceManagement.repository.StudentRegistrationRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SemesterService {

    private final SemesterRepository semesterRepository;
    private final StudentRegistrationRepo studentRegistrationRepo;

    public String createSemester(SemesterEntity semesterEntity, Integer roll) {

        if (studentRegistrationRepo.existsByRollNumber(roll)) {
            if (semesterRepository.existsByStudentStudentRollNumberAndSemNo(roll, semesterEntity.getSemNo())) {
                return "This sem already exists";
            }
            if (semesterRepository.existsByStudentRollNumberAndSemEndDataGreaterThanEqual(roll, semesterEntity.getSemStartDate())) {

                return "Semester cannot be overlapped";
            }
            if (semesterEntity.getSemStartDate().isAfter(semesterEntity.getSemStartDate())) {


                semesterRepository.save(semesterEntity);
                return "semester created successfully";

            } else {
                return "Semester end date must be after start date";
            }


        } else {
            return "Pls register the student first";
        }

    }


    public String updateSemester(Long semNo, SemesterUpdate semesterUpdate) {
        if(semesterRepository.existsBySemNo(semNo))
        { SemesterEntity semesterEntity=new SemesterEntity();
            if(semesterUpdate.getSemNo()!=null)
            {

                semesterEntity.setSemNo(semesterUpdate.getSemNo());
            }   if(semesterUpdate.getSemEndData()!=null)
            {

                semesterEntity.setSemEndData(semesterUpdate.getSemEndData());
            }   if(semesterUpdate.getSemStartDate()!=null)
        {
                semesterEntity.setSemStartDate(semesterUpdate.getSemStartDate());
            }
            semesterRepository.save(semesterEntity);
            return "semester updated successfully";
        }else
        {
            return "semester not exists";
        }

}

public String deleteSemester(Long semNo)
{
    Long count=semesterRepository.deleteBySemNo(semNo);
if(count==0)
{
    return "semester not exists";
}else {
    return "semester deleted successfully";
}
}
public SemesterResponse viewSemesterByNo(Long semNo)
{
    if(semesterRepository.existsBySemNo(semNo))
    {
        SemesterEntity semesterEntity=semesterRepository.findBySemNo(semNo);


        return SemesterResponse.builder()
                .semEndData(semesterEntity.getSemEndData())
                .semNo(semesterEntity.getSemNo())
                .semId(semesterEntity.getSemId())
                .semStartDate(semesterEntity.getSemStartDate())
                .subjectList(
                        semesterEntity.getSubjects()
                                .stream()
                                .map(subject -> subject.getSubName())
                                .toList()
                )
                .build();

    }
    else {
        throw new SemesterNotFoundException();
    }
}
}
