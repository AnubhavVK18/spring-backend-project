package com.example.school_exam_backend.service;

import com.example.school_exam_backend.dto.ExamRegistrationDTO;
import com.example.school_exam_backend.entity.Exam;
import com.example.school_exam_backend.entity.ExamRegistration;
import com.example.school_exam_backend.entity.StudentRegistration;
import com.example.school_exam_backend.repository.ExamRegistrationRepository;
import com.example.school_exam_backend.repository.ExamRepository;
import com.example.school_exam_backend.repository.StudentRegistrationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamRegistrationService {

    private final ExamRegistrationRepository examRegistrationRepository;
    private final StudentRegistrationRepository studentRegistrationRepository;
    private final ExamRepository examRepository;

    public ExamRegistrationDTO registerForExam(ExamRegistrationDTO dto) {
        StudentRegistration student = studentRegistrationRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Exam exam = examRepository.findById(dto.getExamId())
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        ExamRegistration registration = ExamRegistration.builder()
                .student(student)
                .exam(exam)
                .registrationDate(LocalDateTime.now())
                .build();

        ExamRegistration saved = examRegistrationRepository.save(registration);
        return ExamRegistrationDTO.builder()
                .id(saved.getId())
                .studentId(saved.getStudent().getStudentId())
                .examId(saved.getExam().getId())
                .registrationDate(saved.getRegistrationDate())
                .build();
    }

    public List<ExamRegistrationDTO> getRegistrationsByStudent(String studentId) {
        return examRegistrationRepository.findByStudent_StudentId(studentId).stream()
                .map(reg -> ExamRegistrationDTO.builder()
                        .id(reg.getId())
                        .studentId(reg.getStudent().getStudentId())
                        .examId(reg.getExam().getId())
                        .registrationDate(reg.getRegistrationDate())
                        .build())
                .collect(Collectors.toList());
    }
}
