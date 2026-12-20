package com.euprava.fakultet_service.repository;

import com.euprava.fakultet_service.model.Exam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ExamRepository extends JpaRepository<Exam,Long> {

    List<Exam> findByExamPeriodId(Long examPeriodId);

    boolean existsBySubjectIdAndExamPeriodId(
            Long subjectId, Long examPeriodId);

    @Query("""
        SELECT COUNT(e) FROM Exam e
        WHERE e.classroom.id = :classroomId
        AND e.startTime < :endTime
        AND e.endTime > :startTime
        """)
    long countClassroomConflicts(
            @Param("classroomId") Long classroomId,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime);

    @Query("""
        SELECT COUNT(e) FROM Exam e
        WHERE e.subject.professor.id = :professorId
        AND e.startTime < :endTime
        AND e.endTime > :startTime
        """)
    long countProfessorConflicts(
            @Param("professorId") Long professorId,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime);

}
