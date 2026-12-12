package com.hibernateHW.service.impl;

import com.hibernateHW.entity.ProfessorEntity;
import com.hibernateHW.repository.ProfessorRepository;
import com.hibernateHW.service.ProfessorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfessorServiceImpl implements ProfessorService {
    private final ProfessorRepository professorRepository;

    public ProfessorEntity createProfessor(ProfessorEntity professorEntity) {
        return professorRepository.save(professorEntity);
    }

    @Override
    public ProfessorEntity getProfessorById(Long id) {
        return professorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Professor not found with id: " + id));
    }

    @Override
    public List<ProfessorEntity> getAllProfessor() {
        return professorRepository.findAllWithDetails();
    }
}
