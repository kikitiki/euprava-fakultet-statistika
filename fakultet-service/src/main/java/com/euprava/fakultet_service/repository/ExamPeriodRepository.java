package com.euprava.fakultet_service.repository;

import com.euprava.fakultet_service.model.ExamPeriod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ExamPeriodRepository extends JpaRepository<ExamPeriod,Long> {

    List<ExamPeriod> findByRegistrationStartLessThanEqualAndRegistrationEndGreaterThanEqual(
            LocalDateTime start, LocalDateTime end);

}
