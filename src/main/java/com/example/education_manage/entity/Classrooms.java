package com.example.education_manage.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "classroom")
public class Classrooms {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String className;
    int numberOfStudent;
    String description;

    @ManyToOne(fetch = FetchType.EAGER) // mỗi user có 1 role
    @JoinColumn(name = "subject_id") // tên cột trong bảng users
    // Hibernate sẽ tạo bảng users có cột role_id, và sẽ sinh foreign key
    Subjects subjects;
    @ManyToOne
    @JoinColumn(name = "room_id") // cột foreign key trong bảng classroom
    Room room;
    @OneToMany(mappedBy = "classroom", cascade = CascadeType.ALL, orphanRemoval = true)
    List<ClassroomTeacher> classroomTeacher;
    @OneToMany(mappedBy = "classroom", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ClassroomSchedule> classroomSchedules;
}
