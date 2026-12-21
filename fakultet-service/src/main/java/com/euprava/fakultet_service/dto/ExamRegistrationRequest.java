package com.euprava.fakultet_service.dto;

public class ExamRegistrationRequest {

    private Long studentId;
    private Long examId;

    public ExamRegistrationRequest() {
    }

    public ExamRegistrationRequest(Long studentId, Long examId) {
        this.studentId = studentId;
        this.examId = examId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public Long getExamId() {
        return examId;
    }

    public void setExamId(Long examId) {
        this.examId = examId;
    }
}
