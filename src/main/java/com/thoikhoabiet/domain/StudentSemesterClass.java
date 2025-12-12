package com.thoikhoabiet.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "student_semester_class")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentSemesterClass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "class_id", nullable = false)
    private ClassEntity classEntity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "semester_id", nullable = false)
    private Semester semester;
}

