package com.example.school_exam_backend.controller;

import com.example.school_exam_backend.dto.ExamRequest;
import com.example.school_exam_backend.dto.ExamResponse;
import com.example.school_exam_backend.service.ExamService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exams")
@RequiredArgsConstructor
@Tag(name = "Exam Management", description = "APIs for managing exams")
public class ExamController {

    private final ExamService examService;

    @PostMapping
    @Operation(summary = "Create a new exam", description = "Accessible by TEACHER or ADMIN")
    @PreAuthorize("hasAuthority('ROLE_TEACHER') or hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<String> createExam(
            @RequestBody ExamRequest request,
            @RequestHeader(name = "Authorization", required = false) String token
    ) {
        System.out.println("🟡 Received Authorization Header: " + token);
        examService.createExam(request, token);
        return ResponseEntity.ok("Exam created successfully");
    }

    @GetMapping
    @Operation(summary = "Get list of exams", description = "Accessible by TEACHER or ADMIN")
    @PreAuthorize("hasAuthority('ROLE_TEACHER') or hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<List<ExamResponse>> getAllExams(@RequestHeader(name = "Authorization", required = false) String token) {
        System.out.println("🟢 GET /api/exams Authorization Header: " + token);
        return ResponseEntity.ok(examService.getAllExams());
    }
}
