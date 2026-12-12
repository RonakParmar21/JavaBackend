package com.hibernateHW.controller;

import com.hibernateHW.entity.AdmissionRecordEntity;
import com.hibernateHW.entity.StudentEntity;
import com.hibernateHW.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<StudentEntity> createStudent(@RequestBody StudentEntity student) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createStudent(student));
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<StudentEntity> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @PostMapping(path = "/{studentId}/admission-record")
    public ResponseEntity<StudentEntity> assignAdmissionRecord(@PathVariable Long studentId, @RequestBody AdmissionRecordEntity record) {
        return ResponseEntity.ok(studentService.assignAdmissionRecordToStudent(studentId, record));
    }

    @PutMapping(path = "/{studentId}/subjects/{subjectId}")
    public ResponseEntity<StudentEntity> assignSubjectToStudent(@PathVariable Long studentId, @PathVariable Long subjectId) {
        return ResponseEntity.ok(studentService.assignSubjectToStudent(studentId, subjectId));
    }

    @PutMapping(path = "/{studentId}/professors/{professorId}")
    public ResponseEntity<StudentEntity> assignProfessorToStudent(@PathVariable Long studentId, @PathVariable Long professorId) {
        return ResponseEntity.ok(studentService.assignProfessorToStudent(studentId, professorId));
    }

}
