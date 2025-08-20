package com.example.school_exam_backend.controller;

import com.example.school_exam_backend.dto.StudentRegistrationDTO;
import com.example.school_exam_backend.service.StudentRegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentRegistrationController {

    @Autowired
    private StudentRegistrationService studentRegistrationService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public ResponseEntity<StudentRegistrationDTO> registerStudent(@RequestBody StudentRegistrationDTO dto) {
        StudentRegistrationDTO saved = studentRegistrationService.registerStudent(dto);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public ResponseEntity<List<StudentRegistrationDTO>> getAllStudents() {
        return ResponseEntity.ok(studentRegistrationService.getAllStudents());
    }

    @GetMapping("/{studentId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public ResponseEntity<StudentRegistrationDTO> getStudentById(@PathVariable String studentId) {
        return ResponseEntity.ok(studentRegistrationService.getStudentById(studentId));
    }

    @GetMapping("/email/{email}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public ResponseEntity<StudentRegistrationDTO> getStudentByEmail(@PathVariable String email) {
        return ResponseEntity.ok(studentRegistrationService.getStudentByEmail(email));
    }
}
