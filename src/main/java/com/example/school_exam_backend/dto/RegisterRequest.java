package com.example.school_exam_backend.dto;

import com.example.school_exam_backend.entity.Role;
import lombok.Data;

@Data
public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private Role role;
}
