package com.example.school_exam_backend.controller;

import com.example.school_exam_backend.entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@CrossOrigin
public class UserController {

    // This endpoint is protected: needs valid JWT
    @GetMapping("/profile")
    public ResponseEntity<?> getUserProfile(Authentication authentication) {
        User user = (User) authentication.getPrincipal();

        return ResponseEntity.ok(
                "Welcome, " + user.getName() + "! Your role is: " + user.getRole()
        );
    }

    // Admin-only route
    @GetMapping("/admin-dashboard")
    public ResponseEntity<?> adminDashboard(Authentication authentication) {
        User user = (User) authentication.getPrincipal();

        if (!user.getRole().toString().equals("ADMIN")) {
            return ResponseEntity.status(403).body("Access denied. Admins only.");
        }

        return ResponseEntity.ok("Welcome Admin! Here is your dashboard data...");
    }
}

