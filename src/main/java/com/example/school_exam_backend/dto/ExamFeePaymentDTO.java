package com.example.school_exam_backend.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExamFeePaymentDTO {
    private Long id;
    private Long examRegistrationId;
    private BigDecimal amount;
    private LocalDateTime paymentDate;
    private boolean paymentVerified;
}
