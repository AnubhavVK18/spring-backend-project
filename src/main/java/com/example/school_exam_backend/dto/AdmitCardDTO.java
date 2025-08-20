package com.example.school_exam_backend.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
public class AdmitCardDTO {
    private String studentName;
    private String studentId;
    private String examName;
    private String subject;
    private LocalDate examDate;
    private boolean feeVerified;
}
