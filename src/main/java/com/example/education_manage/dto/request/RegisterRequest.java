package com.example.education_manage.dto.request;

import com.example.education_manage.entity.Roles;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RegisterRequest {
    String email;
    String username;
    String password;
    String firstName;
    String lastName;
    String PhoneNumber;
//    Roles role;
    LocalDate birthDate;
}
