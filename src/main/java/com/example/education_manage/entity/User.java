package com.example.education_manage.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String email;
    String username;
    String firstName;
    String lastName;
    String password;
    String phoneNumber;
    LocalDate birthDate;
    String createAt;
    @ManyToOne(fetch = FetchType.EAGER) // mỗi user có 1 role
    @JoinColumn(name = "role_id") // tên cột trong bảng users
            // Hibernate sẽ tạo bảng users có cột role_id, và sẽ sinh foreign key
    Roles role;
}
