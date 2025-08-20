package com.example.school_exam_backend.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentRegistrationDTO {
    private String studentId;
    private String name;
    private String email;
    private String registrationNumber;
    private String department;
    private Integer semester;
}

