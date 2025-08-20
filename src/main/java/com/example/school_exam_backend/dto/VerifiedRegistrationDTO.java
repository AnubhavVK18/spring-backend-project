package com.example.school_exam_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
public class VerifiedRegistrationDTO {
    private String studentId;
    private String studentName;
    private String examTitle;
    private String subject;
    private LocalDate examDate;
}
