package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.controller;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.common.PagedResponse;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.request.PatientRequestDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response.PatientResponseDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;

    @PostMapping
    public ResponseEntity<PatientResponseDTO> registerNewPatient(
            @Valid @RequestBody PatientRequestDTO newPatient
            ) {
        return new ResponseEntity<>(patientService.registerNewPatient(newPatient), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<PagedResponse<PatientResponseDTO>> getAllPatient(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(required = false) String search
    ) {
        return ResponseEntity.ok(patientService.getAllPatient(page, size, sortBy, search));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientResponseDTO> getPatientById(@PathVariable Long id) {
        return ResponseEntity.ok(patientService.getPatientById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientResponseDTO> updatePatient(
            @PathVariable Long id,
            @Valid @RequestBody PatientRequestDTO newPatientDetail
    ) {
        return ResponseEntity.ok(patientService.updatePatient(id, newPatientDetail));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> softDeletePatient(@PathVariable Long id) {
        patientService.softDeletePatient(id);
        return ResponseEntity.noContent().build();
    }
}
