package com.example.school_exam_backend.service;

import com.example.school_exam_backend.dto.VerifiedRegistrationDTO;
import com.example.school_exam_backend.entity.ExamRegistration;
import com.example.school_exam_backend.repository.ExamRegistrationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final ExamRegistrationRepository examRegistrationRepository;

    public List<VerifiedRegistrationDTO> getAllVerifiedExamRegistrations() {
        return examRegistrationRepository.findAllWithVerifiedPayments().stream()
                .map(reg -> VerifiedRegistrationDTO.builder()
                        .studentId(reg.getStudent().getStudentId())
                        .studentName(reg.getStudent().getName())
                        .examTitle(reg.getExam().getTitle())
                        .subject(reg.getExam().getSubject())
                        .examDate(reg.getExam().getExamDate())
                        .build()
                )
                .collect(Collectors.toList());
    }
}
