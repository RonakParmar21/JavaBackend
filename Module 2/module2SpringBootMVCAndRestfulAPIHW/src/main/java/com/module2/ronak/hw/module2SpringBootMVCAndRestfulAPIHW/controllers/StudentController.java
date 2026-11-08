package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.controllers;

import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.dto.StudentDTO;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.exceptions.ResourceNotFoundException;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.services.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping(path = "/{studentId}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable(name = "studentId") Long id) {
        Optional<StudentDTO> studentDTO = studentService.getStudentById(id);

        return studentDTO
                .map(studentDTO1 -> ResponseEntity.ok(studentDTO1))
                .orElseThrow(() -> new ResourceNotFoundException("Student not found."));
    }

    @GetMapping
    public ResponseEntity<List<StudentDTO>> getAllStudents() {
        List<StudentDTO> studentDTOList = studentService.getAllStudent();
        if (studentDTOList.isEmpty()) throw new ResourceNotFoundException("Students are not found.");
        return ResponseEntity.ok(studentDTOList);
    }

    @PostMapping
    public ResponseEntity<StudentDTO> createNewStudent(@RequestBody @Valid StudentDTO inputStudent) {
        StudentDTO savedStudent = studentService.createNewStudent(inputStudent);
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    @DeleteMapping(path = "/{studentId}")
    public ResponseEntity<Boolean> deleteStudentById(@PathVariable(name = "studentId") Long id) {
        boolean gotDeleted = studentService.deleteStudentById(id);
        if(gotDeleted) return ResponseEntity.ok(true);
        else return ResponseEntity.notFound().build();
    }

    @PutMapping(path = "/{studentId}")
    public ResponseEntity<StudentDTO> updateStudentById(@RequestBody @Valid StudentDTO inputStudent, @PathVariable(name = "studentId") Long id) {
        return ResponseEntity.ok(studentService.updateStudentById(id, inputStudent));
    }
}
