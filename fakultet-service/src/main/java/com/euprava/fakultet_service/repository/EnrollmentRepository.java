package com.euprava.fakultet_service.repository;

import com.euprava.fakultet_service.model.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment,Long> {

    List<Enrollment> findByStudentId(Long studentId);

    Optional<Enrollment> findFirstByStudentIdOrderByAcademicYearDesc(
            Long studentId);

    boolean existsByStudentIdAndAcademicYear(
            Long studentId, String academicYear);

}
