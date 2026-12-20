package com.euprava.fakultet_service.repository;

import com.euprava.fakultet_service.model.Classroom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClassroomRepository extends JpaRepository<Classroom,Long> {

    Optional<Classroom> findByName(String name);
    List<Classroom> findByCapacityGreaterThanEqual(int capacity);
}
