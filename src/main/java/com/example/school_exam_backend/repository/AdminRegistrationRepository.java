package com.example.school_exam_backend.repository;

import com.example.school_exam_backend.entity.AdminRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AdminRegistrationRepository extends JpaRepository<AdminRegistration, Long> {
    Optional<AdminRegistration> findByEmail(String email);
}
