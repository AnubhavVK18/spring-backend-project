package com.example.school_exam_backend.repository;

import com.example.school_exam_backend.entity.StudentRegistration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRegistrationRepository extends JpaRepository<StudentRegistration, String> {
    Optional<StudentRegistration> findByEmail(String email);
    Optional<StudentRegistration> findByRegistrationNumber(String registrationNumber);
}

