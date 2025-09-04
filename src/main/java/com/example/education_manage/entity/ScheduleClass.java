package com.example.education_manage.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.time.DayOfWeek;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "scheduleClass")
public class ScheduleClass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private DayOfWeek dayOfWeek;  // Thứ 2, Thứ 3,...
    private String time;          // "18:00-20:00"

    @ManyToOne
    private Classrooms classroom;

    @ManyToOne
    private Subjects subject;

    @ManyToOne
    private Room room;
}
