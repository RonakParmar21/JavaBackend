package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.controllers;

import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.dto.HostelStudentDTO;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.exceptions.ResourceNotFoundException;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.services.HostelStudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/hostelstudents")
public class HostelStudentController {

    private final HostelStudentService hostelStudentService;

    public HostelStudentController(HostelStudentService hostelStudentService) {
        this.hostelStudentService = hostelStudentService;
    }

    @GetMapping(path = "/{hostelStudentId")
    public ResponseEntity<HostelStudentDTO> getHostelStudentById(@PathVariable(name = "hostelStudentId") Long id) {
        Optional<HostelStudentDTO> hostelStudentDTO = hostelStudentService.getHostelStudentById(id);

        return hostelStudentDTO
//                .map(hostelStudentDTO1 -> ResponseEntity.ok(hostelStudentDTO1))
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResourceNotFoundException("Hostel Student not found."));
    }

    @GetMapping
    public ResponseEntity<List<HostelStudentDTO>> getAllHostelStudent() {
        List<HostelStudentDTO> hostelStudentDTOList = hostelStudentService.getAllHostelStudent();
        if (hostelStudentDTOList.isEmpty()) throw new ResourceNotFoundException("Hostel student not found.");
        return ResponseEntity.ok(hostelStudentDTOList);
    }

    @PostMapping
    public ResponseEntity<HostelStudentDTO> createNewHostelStudent(@RequestBody @Valid HostelStudentDTO inputHostelStudent) {
        HostelStudentDTO savedHostelStudent = hostelStudentService.createNewHostelStudent(inputHostelStudent);
        return new ResponseEntity<>(savedHostelStudent, HttpStatus.CREATED);
    }

    @DeleteMapping(path = "/{hostelStudentId}")
    public ResponseEntity<Boolean> deleteStudentById(@PathVariable(name = "hostelStudentId") Long id) {
        boolean gotDeleted = hostelStudentService.deleteHostelStudentById(id);
        if (gotDeleted) return ResponseEntity.ok(true);
        else return ResponseEntity.notFound().build();
    }

    @PutMapping(path = "/hostelStudentId")
    public ResponseEntity<HostelStudentDTO> updateStudentById(@PathVariable(name = "hostelStudentId") Long id, HostelStudentDTO inputHostelStudent) {
        return ResponseEntity.ok(hostelStudentService.updateHostelStudentById(id, inputHostelStudent));
    }
}
