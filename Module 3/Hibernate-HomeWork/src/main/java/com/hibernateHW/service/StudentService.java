package com.hibernateHW.service;

import com.hibernateHW.entity.AdmissionRecordEntity;
import com.hibernateHW.entity.StudentEntity;

public interface StudentService {
    StudentEntity createStudent(StudentEntity student);
    StudentEntity assignAdmissionRecordToStudent(Long studentId, AdmissionRecordEntity admissionRecord);
    StudentEntity assignSubjectToStudent(Long studentId, Long subjectId);
    StudentEntity assignProfessorToStudent(Long studentId, Long professorId);
    StudentEntity getStudentById(Long id);
}
