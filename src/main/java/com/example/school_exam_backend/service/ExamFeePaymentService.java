package com.example.school_exam_backend.service;

import com.example.school_exam_backend.dto.ExamFeePaymentDTO;
import com.example.school_exam_backend.entity.ExamFeePayment;
import com.example.school_exam_backend.entity.ExamRegistration;
import com.example.school_exam_backend.repository.ExamFeePaymentRepository;
import com.example.school_exam_backend.repository.ExamRegistrationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ExamFeePaymentService {

    private final ExamFeePaymentRepository examFeePaymentRepository;
    private final ExamRegistrationRepository examRegistrationRepository;

    public ExamFeePaymentDTO makePayment(ExamFeePaymentDTO dto) {
        ExamRegistration registration = examRegistrationRepository.findById(dto.getExamRegistrationId())
                .orElseThrow(() -> new RuntimeException("Exam registration not found"));

        ExamFeePayment payment = ExamFeePayment.builder()
                .examRegistration(registration)
                .amount(dto.getAmount())
                .paymentDate(dto.getPaymentDate())
                .paymentVerified(false)
                .build();

        ExamFeePayment saved = examFeePaymentRepository.save(payment);
        return ExamFeePaymentDTO.builder()
                .id(saved.getId())
                .examRegistrationId(saved.getExamRegistration().getId())
                .amount(saved.getAmount())
                .paymentDate(saved.getPaymentDate())
                .paymentVerified(saved.isPaymentVerified())
                .build();
    }

    public ExamFeePaymentDTO verifyPayment(Long paymentId) {
        ExamFeePayment payment = examFeePaymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setPaymentVerified(true);
        ExamFeePayment updated = examFeePaymentRepository.save(payment);

        return ExamFeePaymentDTO.builder()
                .id(updated.getId())
                .examRegistrationId(updated.getExamRegistration().getId())
                .amount(updated.getAmount())
                .paymentDate(updated.getPaymentDate())
                .paymentVerified(updated.isPaymentVerified())
                .build();
    }
}
