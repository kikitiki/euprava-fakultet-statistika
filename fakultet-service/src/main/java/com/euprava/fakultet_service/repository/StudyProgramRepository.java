package com.euprava.fakultet_service.repository;

import com.euprava.fakultet_service.model.StudyProgram;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudyProgramRepository extends JpaRepository<StudyProgram,Long> {

}
