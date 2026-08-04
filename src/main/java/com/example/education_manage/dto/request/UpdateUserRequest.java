package com.example.education_manage.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UpdateUserRequest {
    Long id;
    String email;
    String phoneNumber;
    String username;
    String firstName;
    String lastName;
    LocalDate birthDate;
}
