package com.example.school_exam_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "student_registration")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentRegistration {

    @Id
    @Column(name = "student_id", length = 20)
    private String studentId;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false, unique = true, length = 20)
    private String registrationNumber;

    @Column(length = 100)
    private String department;

    private Integer semester;

    @ManyToOne
    @JoinColumn(name = "email", referencedColumnName = "email", insertable = false, updatable = false)
    private User user;
}

