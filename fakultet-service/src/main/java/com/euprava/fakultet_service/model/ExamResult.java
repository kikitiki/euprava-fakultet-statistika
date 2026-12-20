package com.euprava.fakultet_service.model;

import jakarta.persistence.*;

@Entity
@Table(name = "exam_results")

public class ExamResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "exam_registration_id",
            nullable = false, unique = true)
    private ExamRegistration examRegistration;

    private Integer grade;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ExamResultStatus status;

    public ExamResult() {
    }

    public ExamResult(ExamRegistration examRegistration,
                      Integer grade,
                      ExamResultStatus status) {
        this.examRegistration = examRegistration;
        this.grade = grade;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public ExamRegistration getExamRegistration() {
        return examRegistration;
    }

    public void setExamRegistration(
            ExamRegistration examRegistration) {
        this.examRegistration = examRegistration;
    }

    public Integer getGrade() {
        return grade;
    }

    public void setGrade(Integer grade) {
        this.grade = grade;
    }

    public ExamResultStatus getStatus() {
        return status;
    }

    public void setStatus(ExamResultStatus status) {
        this.status = status;
    }

}
