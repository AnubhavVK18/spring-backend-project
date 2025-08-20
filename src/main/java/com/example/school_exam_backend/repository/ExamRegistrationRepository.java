package com.example.school_exam_backend.repository;

import com.example.school_exam_backend.entity.ExamRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.List;

public interface ExamRegistrationRepository extends JpaRepository<ExamRegistration, Long> {
    List<ExamRegistration> findByStudent_StudentId(String studentId);
    List<ExamRegistration> findByExam_Id(Long examId);


    Optional<ExamRegistration> findByStudent_StudentIdAndExam_Id(String studentId, Long examId);
    @Query("""
    SELECT r
    FROM ExamRegistration r
    JOIN FETCH r.exam e
    JOIN FETCH r.student s
    WHERE EXISTS (
        SELECT 1
        FROM ExamFeePayment p
        WHERE p.examRegistration.id = r.id
        AND p.paymentVerified = true
    )
""")
    List<ExamRegistration> findAllWithVerifiedPayments();
}
