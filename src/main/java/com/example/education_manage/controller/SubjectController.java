package com.example.education_manage.controller;

import com.example.education_manage.dto.request.CreateSubjectRequest;
import com.example.education_manage.dto.request.UpdateSubjectRequest;
import com.example.education_manage.dto.response.SubjectResponse;
import com.example.education_manage.entity.Subjects;
import com.example.education_manage.helper.DataResponse;
import com.example.education_manage.service.SubjectService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/subject")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class SubjectController {
    SubjectService subjectService;

    @PostMapping("/createSubject")
    @PreAuthorize("hasRole('ADMIN')")
    DataResponse<SubjectResponse> createSubject(@RequestBody CreateSubjectRequest createSubjectRequest){
        var data = subjectService.createSubject(createSubjectRequest);
        return new DataResponse<>(1000,"success", "Tạo môn thành công!", data);
    }

    @GetMapping("/getSubjects")
    DataResponse<List<Subjects>> getSubjects(){
        var data = subjectService.getSubjects();
        return new DataResponse<>(1000,"success", "Lấy danh sách môn học thành công!", data);
    }

    @PutMapping("/updateSubject")
    DataResponse<SubjectResponse> updateSubjects(@RequestBody UpdateSubjectRequest updateSubjectRequest){
        var data = subjectService.updateSubject(updateSubjectRequest);
        return new DataResponse<>(1000,"success", "Cập nhật môn học thành công!", data);
    }

    @DeleteMapping("/deleteSubject/{subjectId}")
    DataResponse<SubjectResponse> removeSubject(@PathVariable Long subjectId){
        subjectService.removeSubject(subjectId);
        return new DataResponse<>(1000,"success", "Xóa môn học thành công!", null);
    }
}
