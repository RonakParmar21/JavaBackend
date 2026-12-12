package com.hibernateHW.service;

import com.hibernateHW.entity.ProfessorEntity;

import java.util.List;

public interface ProfessorService {
    ProfessorEntity createProfessor(ProfessorEntity professorEntity);
    ProfessorEntity getProfessorById(Long id);
    List<ProfessorEntity> getAllProfessor();
}
