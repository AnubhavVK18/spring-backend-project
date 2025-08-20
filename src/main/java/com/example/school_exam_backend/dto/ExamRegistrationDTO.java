package com.example.school_exam_backend.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExamRegistrationDTO {
    private Long id;
    private String studentId;
    private Long examId;
    private LocalDateTime registrationDate;
}
