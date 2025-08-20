package com.example.school_exam_backend.service.impl;

import com.example.school_exam_backend.dto.StudentMarksDTO;
import com.example.school_exam_backend.entity.StudentMarks;
import com.example.school_exam_backend.repository.ExamRepository;
import com.example.school_exam_backend.repository.StudentMarksRepository;
import com.example.school_exam_backend.repository.StudentRegistrationRepository;
import com.example.school_exam_backend.service.StudentMarksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentMarksServiceImpl implements StudentMarksService {

    @Autowired
    private StudentMarksRepository studentMarksRepository;

    @Autowired
    private StudentRegistrationRepository studentRegistrationRepository;

    @Autowired
    private ExamRepository examRepository;

    @Override
    public StudentMarksDTO saveStudentMarks(StudentMarksDTO studentMarksDTO) {

        // ✅ Convert and save
        StudentMarks studentMarks = convertToEntity(studentMarksDTO);
        StudentMarks saved = studentMarksRepository.save(studentMarks);

        return convertToDTO(saved);
    }

    @Override
    public List<StudentMarksDTO> getAllStudentMarks() {
        return studentMarksRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<StudentMarksDTO> getMarksByStudentId(String studentId) {
        return studentMarksRepository.findByStudent_StudentId(studentId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<StudentMarksDTO> getMarksByExamId(Long examId) {
        return studentMarksRepository.findByExam_Id(examId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // ✅ Convert Entity → DTO
    private StudentMarksDTO convertToDTO(StudentMarks marks) {
        StudentMarksDTO dto = new StudentMarksDTO();
        dto.setId(marks.getId());
        dto.setStudentId(marks.getStudent().getStudentId());
        dto.setExamId(marks.getExam().getId());
        dto.setScore(marks.getScore());
        dto.setGrade(marks.getGrade());
        return dto;
    }

    // ✅ Convert DTO → Entity (Fixed for insertable=false case)
    private StudentMarks convertToEntity(StudentMarksDTO dto) {
        var studentOpt = studentRegistrationRepository.findById(dto.getStudentId());
        var examOpt = examRepository.findById(dto.getExamId());

        if (studentOpt.isEmpty()) {
            throw new RuntimeException("Student not found with ID: " + dto.getStudentId());
        }

        if (examOpt.isEmpty()) {
            throw new RuntimeException("Exam not found with ID: " + dto.getExamId());
        }

        StudentMarks entity = new StudentMarks();
        entity.setStudentId(dto.getStudentId());   // needed due to insertable=false
        entity.setStudent(studentOpt.get());       // set for reference mapping
        entity.setExamId(dto.getExamId());
        entity.setExam(examOpt.get());
        entity.setScore(dto.getScore());
        entity.setGrade(dto.getGrade());
        return entity;
    }

}

