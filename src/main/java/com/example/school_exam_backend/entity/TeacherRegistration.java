package com.example.school_exam_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "teacher_registration")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeacherRegistration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "employment_number", unique = true)
    private String employmentNumber;

    @Column(unique = true)
    private String email;

    @Column(name = "mobile_number")
    private String mobileNumber;

    private Integer age;
}
