package com.hibernateHW.service.impl;

import com.hibernateHW.entity.ProfessorEntity;
import com.hibernateHW.entity.SubjectEntity;
import com.hibernateHW.repository.ProfessorRepository;
import com.hibernateHW.repository.SubjectRepository;
import com.hibernateHW.service.SubjectService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SubjectServiceImpl implements SubjectService {
    private final SubjectRepository subjectRepository;
    private final ProfessorRepository professorRepository;

    @Override
    public SubjectEntity createSubject(SubjectEntity subjectEntity) {
        return subjectRepository.save(subjectEntity);
    }

    @Override
    @Transactional
    public SubjectEntity assignProfessorToSubject(Long subjectId, Long professorId) {
        SubjectEntity subject = subjectRepository.findById(subjectId)
                .orElseThrow();

        ProfessorEntity professor = professorRepository.findById(professorId)
                .orElseThrow();

        subject.setProfessor(professor);
        professor.getSubjectEntity().add(subject);

        return subject;
    }
}
