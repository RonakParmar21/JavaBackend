package com.hibernateHW.controller;

import com.hibernateHW.dto.ProfessorDTO;
import com.hibernateHW.entity.ProfessorEntity;
import com.hibernateHW.service.ProfessorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/professors")
@RequiredArgsConstructor
public class ProfessorController {
    private final ProfessorService professorService;

   @PostMapping
    public ResponseEntity<ProfessorEntity> createProfessor(@RequestBody ProfessorEntity professorEntity) {
       return ResponseEntity.status(HttpStatus.CREATED).body(professorService.createProfessor(professorEntity));
   }

   @GetMapping(path = "/{id}")
    public ResponseEntity<ProfessorEntity> getProfessorById(@PathVariable Long id) {
       return ResponseEntity.ok(professorService.getProfessorById(id));
   }

   @GetMapping
    public ResponseEntity<List<ProfessorEntity>> getAllProfessor() {
       return ResponseEntity.ok(professorService.getAllProfessor());
   }
}
