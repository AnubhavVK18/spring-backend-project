package com.example.school_exam_backend.service;

import com.example.school_exam_backend.dto.JwtResponse;
import com.example.school_exam_backend.dto.LoginRequest;
import com.example.school_exam_backend.dto.RegisterRequest;
import com.example.school_exam_backend.entity.Role;
import com.example.school_exam_backend.entity.User;
import com.example.school_exam_backend.repository.UserRepository;
import com.example.school_exam_backend.jwt.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtService jwtService;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    /**
     * Registers a new user and returns JWT token response.
     */
    public JwtResponse registerUser(RegisterRequest request) {
        if (request == null || request.getEmail() == null) {
            throw new IllegalArgumentException("Email must not be null");
        }

        if (userRepository.existsById(request.getEmail())) {
            throw new RuntimeException("User already exists");
        }

        Role role = request.getRole();
        if (role == null) {
            throw new IllegalArgumentException("Role must be specified");
        }

        User user = User.builder()
                .email(request.getEmail())
                .name(request.getName())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(role)
                .build();

        userRepository.save(user);

        return new JwtResponse(
                jwtService.generateToken(user.getEmail(), user.getRole().toString()),
                user.getRole(),
                user.getEmail()
        );
    }

    /**
     * Authenticates a user and returns a valid JWT token response.
     */
    public JwtResponse loginUser(LoginRequest request) {
        if (request == null || request.getEmail() == null || request.getPassword() == null) {
            throw new IllegalArgumentException("Email and password must not be null");
        }

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return new JwtResponse(
                jwtService.generateToken(user.getEmail(), user.getRole().toString()),
                user.getRole(),
                user.getEmail()
        );
    }
}
