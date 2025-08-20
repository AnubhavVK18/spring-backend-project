
package com.example.school_exam_backend.service;

import com.example.school_exam_backend.dto.StudentRegistrationDTO;

import java.util.List;

public interface StudentRegistrationService {
    StudentRegistrationDTO registerStudent(StudentRegistrationDTO dto);
    List<StudentRegistrationDTO> getAllStudents();
    StudentRegistrationDTO getStudentById(String studentId);
    StudentRegistrationDTO getStudentByEmail(String email);

}
