package com.example.education_manage.repository;

import com.example.education_manage.entity.Classrooms;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClassroomRepository extends JpaRepository<Classrooms, Long> {
}
