package com.example.school_exam_backend.service.impl;

import com.example.school_exam_backend.dto.StudentRegistrationDTO;
import com.example.school_exam_backend.entity.StudentRegistration;
import com.example.school_exam_backend.repository.StudentRegistrationRepository;
import com.example.school_exam_backend.service.StudentRegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentRegistrationServiceImpl implements StudentRegistrationService {

    @Autowired
    private StudentRegistrationRepository studentRegistrationRepository;

    @Override
    public StudentRegistrationDTO registerStudent(StudentRegistrationDTO dto) {
        StudentRegistration student = convertToEntity(dto);
        StudentRegistration saved = studentRegistrationRepository.save(student);
        return convertToDTO(saved);
    }

    @Override
    public List<StudentRegistrationDTO> getAllStudents() {
        List<StudentRegistration> students = studentRegistrationRepository.findAll();
        return students.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public StudentRegistrationDTO getStudentById(String studentId) {
        StudentRegistration student = studentRegistrationRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + studentId));
        return convertToDTO(student);
    }

    @Override
    public StudentRegistrationDTO getStudentByEmail(String email) {
        StudentRegistration student = studentRegistrationRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Student not found with email: " + email));
        return convertToDTO(student);
    }

    // Convert entity to DTO
    private StudentRegistrationDTO convertToDTO(StudentRegistration student) {
        StudentRegistrationDTO dto = new StudentRegistrationDTO();
        dto.setStudentId(student.getStudentId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setRegistrationNumber(student.getRegistrationNumber());
        dto.setDepartment(student.getDepartment());
        dto.setSemester(student.getSemester());
        return dto;
    }

    // Convert DTO to entity
    private StudentRegistration convertToEntity(StudentRegistrationDTO dto) {
        StudentRegistration student = new StudentRegistration();
        student.setStudentId(dto.getStudentId());
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setRegistrationNumber(dto.getRegistrationNumber());
        student.setDepartment(dto.getDepartment());
        student.setSemester(dto.getSemester());
        return student;
    }
}
