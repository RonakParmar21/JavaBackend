package com.hibernateHW.controller;

import com.hibernateHW.entity.SubjectEntity;
import com.hibernateHW.service.SubjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api/subjects")
@RequiredArgsConstructor
public class SubjectController {
    private final SubjectService subjectService;

    @PostMapping
    public ResponseEntity<SubjectEntity> createSubject(@RequestBody SubjectEntity subject) {
        return ResponseEntity.status(HttpStatus.CREATED).body(subjectService.createSubject(subject));
    }

    @PutMapping(path = "/{subjectId}/professor/{professorId}")
    public ResponseEntity<SubjectEntity> assignProfessorToSubject(@PathVariable Long subjectId, @PathVariable Long professorId) {
        return ResponseEntity.ok(subjectService.assignProfessorToSubject(subjectId, professorId));
    }
}
