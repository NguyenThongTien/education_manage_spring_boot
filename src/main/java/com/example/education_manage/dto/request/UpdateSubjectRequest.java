package com.example.education_manage.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UpdateSubjectRequest {
    Long id;
    String nameSubject;
    int codeSubject;
    String description;
    boolean activeSubject;
}
