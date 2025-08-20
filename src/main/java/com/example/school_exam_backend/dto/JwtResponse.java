package com.example.school_exam_backend.dto;

import com.example.school_exam_backend.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JwtResponse {
    private String token;
    private Role role;
    private String email;
}
