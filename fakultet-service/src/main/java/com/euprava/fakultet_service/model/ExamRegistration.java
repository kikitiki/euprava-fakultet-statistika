package com.euprava.fakultet_service.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "exam_registrations",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"student_id", "exam_id"}
                )
        })
public class ExamRegistration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "exam_id", nullable = false)
    private Exam exam;

    @Column(nullable = false)
    private LocalDateTime registrationDate;

    public ExamRegistration() {
    }

    public ExamRegistration(Student student, Exam exam,
                            LocalDateTime registrationDate) {
        this.student = student;
        this.exam = exam;
        this.registrationDate = registrationDate;
    }

    public Long getId() {
        return id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Exam getExam() {
        return exam;
    }

    public void setExam(Exam exam) {
        this.exam = exam;
    }

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(
            LocalDateTime registrationDate) {
        this.registrationDate = registrationDate;
    }

}
