package com.hibernateHW.repository;

import com.hibernateHW.entity.StudentEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity, Long> {

    @EntityGraph(attributePaths = {"admissionRecord", "professors", "subjects"})
    Optional<StudentEntity> findWIthDetailsById(Long id);
}
