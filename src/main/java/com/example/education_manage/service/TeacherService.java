package com.example.education_manage.service;


import com.example.education_manage.dto.request.CreateSubjectRequest;
import com.example.education_manage.dto.request.TeacherRequest;
import com.example.education_manage.dto.response.SubjectResponse;
import com.example.education_manage.dto.response.TeacherResponse;
import com.example.education_manage.dto.response.UserDTO;
import com.example.education_manage.entity.Subjects;
import com.example.education_manage.entity.Teacher;
import com.example.education_manage.entity.User;
import com.example.education_manage.exceptions.AppExceptions;
import com.example.education_manage.exceptions.ErrorCode;
import com.example.education_manage.mapper.UserMapper;
import com.example.education_manage.repository.TeacherRepository;
import com.example.education_manage.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TeacherService {
    TeacherRepository teacherRepository;
    UserRepository userRepository;

    public TeacherResponse createTeacher(TeacherRequest teacherRequest){
        User user = userRepository.findByPhoneNumber(teacherRequest.getPhoneNumber())
                .orElseThrow(() -> new AppExceptions(ErrorCode.USER_EXISTED));

        Teacher teacher =  Teacher.builder()
                .teacherCode(teacherRequest.getTeacherCode())
                .specialization(teacherRequest.getSpecialization())
                .id(teacherRequest.getUserId())
                .user(user)
                .build();
        Teacher save = teacherRepository.save(teacher);


        UserDTO userDTO = UserMapper.toDTO(user);
        return TeacherResponse.builder()
                .teacherCode(save.getTeacherCode())
                .specialization(save.getSpecialization())
                .userDTO(userDTO)
                .build();
    }

    public TeacherResponse updateTeacher(TeacherRequest teacherRequest){

//        Subjects updateSubject = subjectRepository.findById(updateSubjectRequest.getId())
//                .orElseThrow(() -> new AppExceptions(ErrorCode.SUBJECT_EXISTED));
//        updateSubject.setCodeSubject(updateSubjectRequest.getCodeSubject());
//        updateSubject.setNameSubject(updateSubjectRequest.getNameSubject());
//        updateSubject.setDescription(updateSubjectRequest.getDescription());
//        updateSubject.setActiveSubject(updateSubjectRequest.isActiveSubject());
//        Subjects update = subjectRepository.save(updateSubject);
//        return new SubjectResponse(update.getNameSubject(), update.getCodeSubject(),
//                update.getDescription(), update.isActiveSubject());
        User user = userRepository.findByPhoneNumber(teacherRequest.getPhoneNumber())
                .orElseThrow(() -> new AppExceptions(ErrorCode.USER_EXISTED));

        Teacher teacher =  Teacher.builder()
                .teacherCode(teacherRequest.getTeacherCode())
                .specialization(teacherRequest.getSpecialization())
                .id(teacherRequest.getUserId())
                .user(user)
                .build();
        Teacher save = teacherRepository.save(teacher);


        UserDTO userDTO = UserMapper.toDTO(user);
        return TeacherResponse.builder()
                .teacherCode(save.getTeacherCode())
                .specialization(save.getSpecialization())
                .userDTO(userDTO)
                .build();
    }
}
