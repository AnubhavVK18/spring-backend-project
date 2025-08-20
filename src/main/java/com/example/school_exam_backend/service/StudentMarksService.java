
package com.example.school_exam_backend.service;

import com.example.school_exam_backend.dto.StudentMarksDTO;

import java.util.List;

public interface StudentMarksService {

    StudentMarksDTO saveStudentMarks(StudentMarksDTO studentMarksDTO);

    List<StudentMarksDTO> getAllStudentMarks();

    List<StudentMarksDTO> getMarksByStudentId(String studentId);

    List<StudentMarksDTO> getMarksByExamId(Long examId);
}
