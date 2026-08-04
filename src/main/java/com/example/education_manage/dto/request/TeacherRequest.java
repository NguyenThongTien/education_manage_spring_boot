package com.example.education_manage.dto.request;

import com.example.education_manage.entity.User;
import jakarta.persistence.OneToOne;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TeacherRequest {
     String teacherCode;
     String specialization;
     String phoneNumber;
     Long userId;
}
