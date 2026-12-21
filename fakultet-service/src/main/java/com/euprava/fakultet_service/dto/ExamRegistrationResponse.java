package com.euprava.fakultet_service.dto;

import java.time.LocalDateTime;

public class ExamRegistrationResponse {

    private Long registrationId;
    private Long studentId;
    private String studentName;
    private Long examId;
    private String subjectName;
    private String examPeriodName;
    private LocalDateTime examStartTime;
    private LocalDateTime registrationDate;
    private String message;

    public ExamRegistrationResponse() {
    }

    public ExamRegistrationResponse(Long registrationId, Long studentId,
                                    String studentName, Long examId,
                                    String subjectName,
                                    String examPeriodName,
                                    LocalDateTime examStartTime,
                                    LocalDateTime registrationDate, String message) {
        this.registrationId = registrationId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.examId = examId;
        this.subjectName = subjectName;
        this.examPeriodName = examPeriodName;
        this.examStartTime = examStartTime;
        this.registrationDate = registrationDate;
        this.message = message;
    }

    public Long getRegistrationId() {
        return registrationId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public Long getExamId() {
        return examId;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public String getExamPeriodName() {
        return examPeriodName;
    }

    public LocalDateTime getExamStartTime() {
        return examStartTime;
    }

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }

    public String getMessage() {
        return message;
    }
}

