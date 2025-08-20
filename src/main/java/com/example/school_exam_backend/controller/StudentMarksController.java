package com.example.school_exam_backend.controller;

import com.example.school_exam_backend.dto.StudentMarksDTO;
import com.example.school_exam_backend.service.StudentMarksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student-marks")
public class StudentMarksController {

    @Autowired
    private StudentMarksService studentMarksService;

    @PostMapping
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<StudentMarksDTO> saveStudentMarks(@RequestBody StudentMarksDTO dto) {
        return ResponseEntity.ok(studentMarksService.saveStudentMarks(dto));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public ResponseEntity<List<StudentMarksDTO>> getAllStudentMarks() {
        return ResponseEntity.ok(studentMarksService.getAllStudentMarks());
    }

    @GetMapping("/students/{studentId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public ResponseEntity<List<StudentMarksDTO>> getMarksByStudentId(@PathVariable String studentId) {
        return ResponseEntity.ok(studentMarksService.getMarksByStudentId(studentId));
    }

    @GetMapping("/exams/{examId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public ResponseEntity<List<StudentMarksDTO>> getMarksByExamId(@PathVariable Long examId) {
        return ResponseEntity.ok(studentMarksService.getMarksByExamId(examId));
    }

}
