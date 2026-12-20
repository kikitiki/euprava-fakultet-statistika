package com.euprava.fakultet_service.model;

import jakarta.persistence.*;

@Entity
@Table(name = "subject_enrollments",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"enrollment_id", "subject_id"}
                )
        })
public class SubjectEnrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "enrollment_id", nullable = false)
    private Enrollment enrollment;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "subject_id", nullable = false)
    private Subject subject;

    public SubjectEnrollment() {
    }

    public SubjectEnrollment(Enrollment enrollment,
                             Subject subject) {
        this.enrollment = enrollment;
        this.subject = subject;
    }

    public Long getId() {
        return id;
    }

    public Enrollment getEnrollment() {
        return enrollment;
    }

    public void setEnrollment(Enrollment enrollment) {
        this.enrollment = enrollment;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

}
