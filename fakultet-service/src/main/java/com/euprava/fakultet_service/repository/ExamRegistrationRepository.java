package com.euprava.fakultet_service.repository;

import com.euprava.fakultet_service.model.ExamRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExamRegistrationRepository extends JpaRepository<ExamRegistration, Long> {


    boolean existsByStudentIdAndExamId(
            Long studentId, Long examId);

    List<ExamRegistration> findByStudentId(Long studentId);

    List<ExamRegistration> findByExamId(Long examId);

    long countByExamId(Long examId);

}
