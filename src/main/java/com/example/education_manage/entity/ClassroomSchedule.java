package com.example.education_manage.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "classroom_schedule")
public class ClassroomSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id; // cột id trong DB (nếu không có thì bỏ phần này, dùng @IdClass thay thế)

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "classroom_id", nullable = false)
    Classrooms classroom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "schedule_id", nullable = false)
    Schedule schedule;

    // bạn có thể thêm các cột khác nếu cần
    // private LocalDate assignedDate;
    // private String status;
}
