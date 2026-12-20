package com.euprava.fakultet_service.repository;

import com.euprava.fakultet_service.model.SubjectEnrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubjectEnrollmentRepository extends JpaRepository<SubjectEnrollment,Long> {

    List<SubjectEnrollment> findByEnrollmentId(Long enrollmentId);

    boolean existsByEnrollmentIdAndSubjectId(
            Long enrollmentId, Long subjectId);

    boolean existsByEnrollmentStudentIdAndSubjectId(
            Long studentId, Long subjectId);

}
