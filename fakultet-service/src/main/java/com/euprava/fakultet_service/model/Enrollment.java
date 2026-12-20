package com.euprava.fakultet_service.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "enrollments",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"student_id", "academic_year"}
                )
        })

public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @Column(nullable = false)
    private int studyYear;

    @Column(name = "academic_year", nullable = false)
    private String academicYear;

    @Column(nullable = false)
    private LocalDate enrollmentDate;

    public Enrollment() {
    }

    public Enrollment(Student student, int studyYear,
                      String academicYear,
                      LocalDate enrollmentDate) {
        this.student = student;
        this.studyYear = studyYear;
        this.academicYear = academicYear;
        this.enrollmentDate = enrollmentDate;
    }
}
