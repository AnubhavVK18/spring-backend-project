package com.example.school_exam_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "teacher_access")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeacherAccess {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "teacher_id", nullable = false)
    private TeacherRegistration teacher;

    @Column(name = "teacher_name")
    private String teacherName;

    @Column(name = "employment_number")
    private String employmentNumber;

    @Column(name = "class_name")
    private String className;

    private String subject;
}
