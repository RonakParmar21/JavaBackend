package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.controller;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.common.PagedResponse;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.request.DepartmentRequestDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response.DepartmentResponseDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api/departments")
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<DepartmentResponseDTO> createDepartment(
            @Valid @RequestBody DepartmentRequestDTO newDepartment
            ) {
        return new ResponseEntity<>(departmentService.createDepartment(newDepartment), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<PagedResponse<DepartmentResponseDTO>> getAllDepartments(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(required = false) String search
    ) {
        return ResponseEntity.ok(departmentService.getAllDepartments(page, size, sortBy, search));
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<DepartmentResponseDTO> getDepartmentById(@PathVariable Long id) {
        return ResponseEntity.ok(departmentService.getDepartmentById(id));
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<DepartmentResponseDTO> updateDepartment(
            @PathVariable Long id,
            @Valid @RequestBody DepartmentRequestDTO updateDepartment
    ) {
        return ResponseEntity.ok(departmentService.updateDepartment(id, updateDepartment));
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> softDeleteDepartment(@PathVariable Long id) {
        departmentService.softDeleteDepartment(id);
        return ResponseEntity.noContent().build();
    }
}
