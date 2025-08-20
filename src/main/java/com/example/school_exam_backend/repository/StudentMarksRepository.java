package com.example.school_exam_backend.repository;

import com.example.school_exam_backend.entity.StudentMarks;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentMarksRepository extends JpaRepository<StudentMarks, Long> {
    List<StudentMarks> findByStudent_StudentId(String studentId);
    List<StudentMarks> findByExam_Id(Long examId);
}

