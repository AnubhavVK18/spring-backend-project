package com.example.school_exam_backend.service;

import com.example.school_exam_backend.dto.AdmitCardDTO;
import com.example.school_exam_backend.entity.ExamFeePayment;
import com.example.school_exam_backend.entity.ExamRegistration;
import com.example.school_exam_backend.repository.ExamFeePaymentRepository;
import com.example.school_exam_backend.repository.ExamRegistrationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdmitCardService {

    private final ExamRegistrationRepository examRegistrationRepository;
    private final ExamFeePaymentRepository examFeePaymentRepository;

    public AdmitCardDTO generateAdmitCard(String studentId, Long examId) {
        ExamRegistration registration = examRegistrationRepository
                .findByStudent_StudentIdAndExam_Id(studentId, examId)
                .orElseThrow(() -> new RuntimeException("Registration not found"));

        ExamFeePayment payment = examFeePaymentRepository
                .findByExamRegistration_Id(registration.getId())
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        if (!payment.isPaymentVerified()) {
            throw new RuntimeException("Fee payment not verified. Cannot generate admit card.");
        }

        return AdmitCardDTO.builder()
                .studentName(registration.getStudent().getName())
                .studentId(studentId)
                .examName(registration.getExam().getTitle())
                .subject(registration.getExam().getSubject())
                .examDate(registration.getExam().getExamDate())
                .feeVerified(true)
                .build();
    }
}
