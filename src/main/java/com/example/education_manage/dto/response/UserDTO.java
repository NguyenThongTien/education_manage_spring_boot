package com.example.education_manage.dto.response;

import com.example.education_manage.entity.Roles;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserDTO {
    Long id;
    String email;
    String username;
    String firstName;
    String lastName;
    String phoneNumber;
    Roles role;
    LocalDate birthDate;
}