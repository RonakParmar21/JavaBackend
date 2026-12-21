package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.controller;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.common.PagedResponse;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.request.DoctorRequestDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response.DoctorResponseDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {
    private final DoctorService doctorService;

    @PostMapping
    public ResponseEntity<DoctorResponseDTO> createDoctor (
            @Valid @RequestBody DoctorRequestDTO newDoctor
            ) {
        return new ResponseEntity<>(doctorService.createDoctor(newDoctor), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<PagedResponse<DoctorResponseDTO>> getAllDoctors(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(required = false) String search
    ) {
        return ResponseEntity.ok(doctorService.getAllDoctors(page, size, sortBy, search));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorResponseDTO> getDoctorById(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.getDoctorById(id));
    }

    @GetMapping("/department/{departmentId}")
    public ResponseEntity<PagedResponse<DoctorResponseDTO>> getDoctorsByDepartmetnId(
            @PathVariable Long departmentId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(required = false) String search
    ) {
        return ResponseEntity.ok(doctorService.getDoctorsByDepartmentId(departmentId, page, size, sortBy, search));
    }

    @GetMapping("/search")
    public ResponseEntity<PagedResponse<DoctorResponseDTO>> searchDoctorBySpecialization(
            @RequestParam String specialization,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(required = false) String search
    ) {
        return ResponseEntity.ok(doctorService.searchDoctorsBySpecialization(specialization, page, size, sortBy, search));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DoctorResponseDTO> updateDoctor(
            @PathVariable Long id,
            @Valid @RequestBody DoctorRequestDTO updateExistingDoctor
    ) {
        return ResponseEntity.ok(doctorService.updateDoctor(id, updateExistingDoctor));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> softDeleteDoctor(@PathVariable Long id) {
        doctorService.softDeleteDoctor(id);
        return ResponseEntity.noContent().build();
    }
}
