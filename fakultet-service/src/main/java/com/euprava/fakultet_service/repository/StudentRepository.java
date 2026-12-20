package com.euprava.fakultet_service.repository;

import com.euprava.fakultet_service.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {

    Optional<Student> findByIndexNumber(String indexNumber);
    Optional<Student> findByEmail(String email);
    boolean existsByIndexNumber(String indexNumber);

    boolean existsByEmail(String email);

}
