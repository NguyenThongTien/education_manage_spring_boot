package com.example.education_manage.service;


import com.example.education_manage.dto.request.CreateSubjectRequest;
import com.example.education_manage.dto.request.UpdateSubjectRequest;
import com.example.education_manage.dto.response.SubjectResponse;
import com.example.education_manage.entity.Room;
import com.example.education_manage.entity.Subjects;
import com.example.education_manage.exceptions.AppExceptions;
import com.example.education_manage.exceptions.ErrorCode;
import com.example.education_manage.repository.SubjectRepository;
import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class SubjectService {
    SubjectRepository subjectRepository;

    public SubjectResponse createSubject(CreateSubjectRequest createSubjectRequest){
        Subjects subjects =  Subjects.builder()
                .codeSubject(createSubjectRequest.getCodeSubject())
                .nameSubject(createSubjectRequest.getNameSubject())
                .description(createSubjectRequest.getDescription())
                .activeSubject(true)
                .build();
        Subjects save = subjectRepository.save(subjects);
        return new SubjectResponse(save.getNameSubject(), save.getCodeSubject(),
                 save.getDescription(), save.isActiveSubject());
    }

    public List<Subjects> getSubjects(){
        return subjectRepository.findAll();
    }

    public SubjectResponse updateSubject(UpdateSubjectRequest updateSubjectRequest){
        Subjects updateSubject = subjectRepository.findById(updateSubjectRequest.getId())
                .orElseThrow(() -> new AppExceptions(ErrorCode.SUBJECT_EXISTED));
        updateSubject.setCodeSubject(updateSubjectRequest.getCodeSubject());
        updateSubject.setNameSubject(updateSubjectRequest.getNameSubject());
        updateSubject.setDescription(updateSubjectRequest.getDescription());
        updateSubject.setActiveSubject(updateSubjectRequest.isActiveSubject());
        Subjects update = subjectRepository.save(updateSubject);
        return new SubjectResponse(update.getNameSubject(), update.getCodeSubject(),
                update.getDescription(), update.isActiveSubject());
    }

    public void removeSubject(Long subjectId){
        if (!subjectRepository.existsById(subjectId)) {
            throw new AppExceptions(ErrorCode.SUBJECT_EXISTED);
        }
        subjectRepository.deleteById(subjectId);
    }
}
