package com.example.school_exam_backend.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentMarksDTO {
    private Long id;
    private String studentId;
    private Long examId;
    private Integer score;
    private String grade;
}

