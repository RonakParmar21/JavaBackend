package com.hibernateHW.service.impl;

import com.hibernateHW.entity.AdmissionRecordEntity;
import com.hibernateHW.entity.ProfessorEntity;
import com.hibernateHW.entity.StudentEntity;
import com.hibernateHW.entity.SubjectEntity;
import com.hibernateHW.repository.ProfessorRepository;
import com.hibernateHW.repository.StudentRepository;
import com.hibernateHW.repository.SubjectRepository;
import com.hibernateHW.service.StudentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final ProfessorRepository professorRepository;

    @Override
    public StudentEntity getStudentById(Long id) {
        return studentRepository.findById(id).orElseThrow();
    }

    private final SubjectRepository subjectRepository;

    @Override
    public StudentEntity createStudent(StudentEntity student) {
        return studentRepository.save(student);
    }

    @Transactional
    @Override
    public StudentEntity assignAdmissionRecordToStudent(Long studentId, AdmissionRecordEntity admissionRecord) {
        StudentEntity student = studentRepository.findById(studentId).orElseThrow();
        student.setAdmissionRecord(admissionRecord);
        admissionRecord.setStudent(student);
        return student;
    }

    @Transactional
    @Override
    public StudentEntity assignSubjectToStudent(Long studentId, Long subjectId) {
        StudentEntity student = studentRepository.findById(studentId).orElseThrow();
        SubjectEntity subject = subjectRepository.findById(subjectId).orElseThrow();

        student.getSubjects().add(subject);
        subject.getStudentEntity().add(student);

        return student;
    }

    @Transactional
    @Override
    public StudentEntity assignProfessorToStudent(Long studentId, Long professorId) {
        StudentEntity student = studentRepository.findById(studentId).orElseThrow();
        ProfessorEntity professor = professorRepository.findById(professorId).orElseThrow();

        student.getProfessors().add(professor);
        professor.getStudentEntity().add(student);

        return student;
    }
}
