package com.attendo.attendancanceManagement.services;

import com.attendo.attendancanceManagement.entity.SemesterEntity;
import com.attendo.attendancanceManagement.entity.Subject;
import com.attendo.attendancanceManagement.exception.SemesterNotFoundException;
import com.attendo.attendancanceManagement.repository.SemesterRepository;
import com.attendo.attendancanceManagement.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SubjectService {
    private final SubjectRepository subjectRepository;
private  final SemesterRepository semesterRepository;

    public String addSubject(Subject subject,Long semNo)
    {
        if(semesterRepository.existsBySemNo(semNo)) {
            if (subjectRepository.existsBySubNameIgnoreCaseAndSemesterSemNo(subject.getSubName().trim(),semNo)) {


                return "This subject already exists";
            }
        }else {
            return "semester not exists";
    }


           SemesterEntity semester=semesterRepository.findBySemNo(semNo);




           subject.setSemester(semester);


           subjectRepository.save(subject);
           return "Subject created successfully";


    }

    public String deleteSubject(String subjectName,Long semoNo)
    {
        if(subjectRepository.existsBySubNameIgnoreCaseAndSemesterSemNo(subjectName,semoNo)) {
           subjectRepository.deleteBySubNameIgnoreCaseAndSemesterSemNo(subjectName,semoNo);

        return "subject deleted successfully";
        }else
        {
            return "subject not exists";
        }
        }

        public List<Subject>viewAllSubject(Long semNo)
        {
            List subjectList = new ArrayList<>(subjectRepository.findAllBySemNo(semNo));
            return subjectList;
        }


        public String updateSubject(String subName,Long semNo)
        {
            Subject subject=new Subject();
          subject=subjectRepository.findBySubNameIgnoreCaseAndSemesterSemNo(subName,semNo).orElseThrow(()->new SemesterNotFoundException());

                if(subName!=null)
                {
                    subject.setSubName(subName);


       subjectRepository.save(subject);



                }
                if(semNo!=null)
                {
                    SemesterEntity semesterEntity= semesterRepository.findBySemNo(semNo);
                    semesterEntity.setSemNo(semNo);

            semesterRepository.save(semesterEntity);
                }
return "Subject updated successfully";

        }

        public Subject viewSpecificSubject(String subName,Long semNo)
        {
            return subjectRepository.findBySubNameIgnoreCaseAndSemesterSemNo(subName,semNo).orElseThrow(()->new SemesterNotFoundException());
        }

}
