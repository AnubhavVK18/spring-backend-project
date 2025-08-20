package com.example.school_exam_backend.repository;

import com.example.school_exam_backend.entity.TeacherRegistration;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRegistrationRepository extends JpaRepository<TeacherRegistration, Long> {
}
