package com.example.school_exam_backend.repository;

import com.example.school_exam_backend.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ExamRepository extends JpaRepository<Exam, Long> {
    List<Exam> findBySubject(String subject);
    List<Exam> findByExamDate(LocalDate date);
}

