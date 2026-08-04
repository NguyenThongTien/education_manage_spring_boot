package com.example.education_manage.dto.response;

import com.example.education_manage.entity.User;
import lombok.*;
import lombok.experimental.FieldDefaults;

@AllArgsConstructor
@NoArgsConstructor
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class TeacherResponse {
     Long id;
     String teacherCode;
     String specialization;
     UserDTO userDTO;
}
