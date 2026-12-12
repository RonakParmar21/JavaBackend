package com.hibernateHW.service;

import com.hibernateHW.entity.SubjectEntity;

public interface SubjectService {
    SubjectEntity createSubject(SubjectEntity subjectEntity);
    SubjectEntity assignProfessorToSubject(Long subjectId, Long professorId);
}
