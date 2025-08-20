package com.example.school_exam_backend.service;

import com.example.school_exam_backend.dto.ExamRequest;
import com.example.school_exam_backend.dto.ExamResponse;
import com.example.school_exam_backend.entity.Exam;
import com.example.school_exam_backend.jwt.JwtService;
import com.example.school_exam_backend.repository.ExamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamService {

    private final ExamRepository examRepository;
    private final JwtService jwtService;

    public void createExam(ExamRequest request, String token) {
        String jwt = token.replace("Bearer ", "");
        String email = jwtService.extractUsername(jwt);

        Exam exam = Exam.builder()
                .title(request.getTitle())
                .subject(request.getSubject())
                .totalMarks(request.getTotalMarks())
                .durationInMinutes(request.getDurationInMinutes()) // ✅ fixed
                .examDate(request.getExamDate())                  // ✅ fixed
                .createdBy(email)
                .build();

        examRepository.save(exam);
    }

    public List<ExamResponse> getAllExams() {
        return examRepository.findAll().stream()
                .map(exam -> new ExamResponse(
                        exam.getTitle(),
                        exam.getSubject(),
                        exam.getTotalMarks(),
                        exam.getDurationInMinutes(),
                        exam.getExamDate().toString(),
                        exam.getCreatedBy()
                ))
                .collect(Collectors.toList());
    }
}
