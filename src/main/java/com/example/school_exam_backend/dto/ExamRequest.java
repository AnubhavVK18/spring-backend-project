package com.example.school_exam_backend.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
public class ExamRequest {

    @Schema(description = "Title of the exam", example = "Mid Term Mathematics")
    private String title;

    @Schema(description = "Subject of the exam", example = "Mathematics")
    private String subject;

    @Schema(description = "Total marks", example = "100")
    private int totalMarks;

    @Schema(description = "Duration in minutes", example = "90")
    private int durationInMinutes; // ✅ match entity field name

    @Schema(description = "Date of exam (format: yyyy-MM-dd)", example = "2025-08-01")
    private LocalDate examDate; // ✅ use LocalDate directly
}
