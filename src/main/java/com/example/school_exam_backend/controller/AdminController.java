package com.example.school_exam_backend.controller;

import com.example.school_exam_backend.dto.VerifiedRegistrationDTO;
import com.example.school_exam_backend.service.AdminService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@Tag(name = "Admin Panel", description = "Admin-only exam data access")
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/verified-registrations")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get all verified exam registrations", description = "Accessible by ADMIN only")
    public ResponseEntity<List<VerifiedRegistrationDTO>> getVerifiedExamRegistrations() {
        return ResponseEntity.ok(adminService.getAllVerifiedExamRegistrations());
    }
}
