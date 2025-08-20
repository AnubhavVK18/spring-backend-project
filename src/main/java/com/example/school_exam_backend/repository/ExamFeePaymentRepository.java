package com.example.school_exam_backend.repository;

import com.example.school_exam_backend.entity.ExamFeePayment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ExamFeePaymentRepository extends JpaRepository<ExamFeePayment, Long> {
    Optional<ExamFeePayment> findByExamRegistration_Id(Long examRegistrationId);
}
