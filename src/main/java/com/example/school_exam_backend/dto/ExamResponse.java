package com.example.school_exam_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExamResponse {
    private String title;
    private String subject;
    private int totalMarks;
    private int duration;
    private String examDate;
    private String createdBy;
}

