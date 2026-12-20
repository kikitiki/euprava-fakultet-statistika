package com.euprava.fakultet_service.repository;

import com.euprava.fakultet_service.model.ExamResult;
import com.euprava.fakultet_service.model.ExamResultStatus;
import com.euprava.fakultet_service.model.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExamResultRepository extends JpaRepository<ExamResult,Long> {

    Optional<ExamResult> findByExamRegistrationId(
            Long examRegistrationId);

    List<ExamResult> findByExamRegistrationStudentId(
            Long studentId);

    boolean existsByExamRegistrationStudentIdAndExamRegistrationExamSubjectIdAndStatus(
            Long studentId,
            Long subjectId,
            ExamResultStatus status);

    @Query("""
        SELECT DISTINCT r.examRegistration.exam.subject
        FROM ExamResult r
        WHERE r.examRegistration.student.id = :studentId
        AND r.status = :status
        """)
    List<Subject> findPassedSubjects(
            @Param("studentId") Long studentId,
            @Param("status") ExamResultStatus status);

}
