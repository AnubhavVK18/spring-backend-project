package com.example.school_exam_backend.repository;

import com.example.school_exam_backend.entity.TeacherAccess;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TeacherAccessRepository extends JpaRepository<TeacherAccess, Long> {
    List<TeacherAccess> findByTeacherId(Long teacherId);
}
