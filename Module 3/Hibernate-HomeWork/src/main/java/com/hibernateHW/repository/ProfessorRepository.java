package com.hibernateHW.repository;

import com.hibernateHW.entity.ProfessorEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProfessorRepository extends JpaRepository<ProfessorEntity, Long> {
    @EntityGraph(attributePaths = {"subjectEntity", "studentEntity"})
    @Query("select p from ProfessorEntity p")
    List<ProfessorEntity> findAllWithDetails();
}
