package com.euprava.fakultet_service.repository;

import com.euprava.fakultet_service.model.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubjectRepository extends JpaRepository<Subject,Long> {

    Optional<Subject> findByCode(String code);

    List<Subject> findByStudyProgramId(Long studyProgramId);

    List<Subject> findByProfessorId(Long professorId);

    List<Subject> findByStudyProgramIdAndStudyYear(
            Long studyProgramId, int studyYear);

}
