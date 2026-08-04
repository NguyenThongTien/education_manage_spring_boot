package com.example.education_manage.repository;

import com.example.education_manage.entity.ClassroomTeacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClassroomTeacherRepository extends JpaRepository<ClassroomTeacher, Long> {
}
