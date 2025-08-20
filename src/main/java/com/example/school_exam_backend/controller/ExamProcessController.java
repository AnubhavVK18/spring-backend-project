package com.example.school_exam_backend.controller;

import com.example.school_exam_backend.dto.AdmitCardDTO;
import com.example.school_exam_backend.dto.ExamRegistrationDTO;
import com.example.school_exam_backend.dto.ExamFeePaymentDTO;
import com.example.school_exam_backend.service.AdmitCardService;
import com.example.school_exam_backend.service.ExamRegistrationService;
import com.example.school_exam_backend.service.ExamFeePaymentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exam")
@RequiredArgsConstructor
@Tag(name = "Exam Registration & Fee", description = "APIs for student exam registration and fee payment flow")
public class ExamProcessController {

    private final ExamRegistrationService examRegistrationService;
    private final ExamFeePaymentService examFeePaymentService;
    private final AdmitCardService admitCardService;


    // ✅ 1. Register for Exam (Student)
    @PostMapping("/register")
    @Operation(summary = "Register for an exam", description = "Accessible by STUDENT")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<ExamRegistrationDTO> registerForExam(@RequestBody ExamRegistrationDTO dto) {
        return ResponseEntity.ok(examRegistrationService.registerForExam(dto));
    }

    // ✅ 2. Get Exam Registrations by Student ID
    @GetMapping("/registrations/student/{studentId}")
    @Operation(summary = "Get exam registrations for student", description = "Accessible by STUDENT or ADMIN")
    @PreAuthorize("hasAnyRole('STUDENT', 'ADMIN')")
    public ResponseEntity<List<ExamRegistrationDTO>> getRegistrationsByStudent(@PathVariable String studentId) {
        return ResponseEntity.ok(examRegistrationService.getRegistrationsByStudent(studentId));
    }

    // ✅ 3. Pay Exam Fee (Student)
    @PostMapping("/payment")
    @Operation(summary = "Make exam fee payment", description = "Accessible by STUDENT")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<ExamFeePaymentDTO> payExamFee(@RequestBody ExamFeePaymentDTO dto) {
        return ResponseEntity.ok(examFeePaymentService.makePayment(dto));
    }

    // ✅ 4. Verify Exam Fee (Admin)
    @PutMapping("/payment/verify/{paymentId}")
    @Operation(summary = "Verify payment by Admin", description = "Accessible by ADMIN")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ExamFeePaymentDTO> verifyExamPayment(@PathVariable Long paymentId) {
        return ResponseEntity.ok(examFeePaymentService.verifyPayment(paymentId));
    }
    @GetMapping("/admit-card/{studentId}/{examId}")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<AdmitCardDTO> generateAdmitCard(
            @PathVariable String studentId,
            @PathVariable Long examId
    ) {
        System.out.println("✅ Student request for admit card");
        return ResponseEntity.ok(admitCardService.generateAdmitCard(studentId, examId));
    }


}
