package com.example.school_exam_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "exams")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Exam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String subject;
    private int totalMarks;

    @Column(name = "duration_in_minutes", nullable = false) // ✅ exact DB column name
    private int durationInMinutes;

    private LocalDate examDate;

    private String createdBy;
}
