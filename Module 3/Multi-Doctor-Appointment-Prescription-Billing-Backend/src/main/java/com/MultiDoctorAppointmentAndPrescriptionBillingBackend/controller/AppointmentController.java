package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.controller;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.common.PagedResponse;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.request.AppointmentRequestDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response.AppointmentResponseDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.type.AppointmentStatus;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {
    private final AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<AppointmentResponseDTO> bookAppointment(
            @Valid @RequestBody AppointmentRequestDTO newAppointment
            ) {
        return new ResponseEntity<>(appointmentService.bookAppointment(newAppointment), HttpStatus.CREATED);
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<PagedResponse<AppointmentResponseDTO>> getAppointmentByDoctorId(
            @PathVariable Long doctorId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(required = false) String search
    ) {
        return ResponseEntity.ok(appointmentService.getAppointmentByDoctor(doctorId, page, size, sortBy, search));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<PagedResponse<AppointmentResponseDTO>> getAppointmentByPatient(
            @PathVariable Long patientId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(required = false) String search
    ) {
        return ResponseEntity.ok(appointmentService.getAppointmentByStatus(patientId, page, size, sortBy, search));
    }

    @GetMapping("/filter")
    public ResponseEntity<PagedResponse<AppointmentResponseDTO>> getAppointmentByStatus(
            @RequestParam AppointmentStatus status,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(required = false) String search
            ) {
        return ResponseEntity.ok(appointmentService.getAppointmentByStatusAndDate(status, date, page, size, sortBy, search));
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<AppointmentResponseDTO> completeAppointment(@PathVariable Long id) {
        return ResponseEntity.ok(appointmentService.completeAppointment(id));
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<AppointmentResponseDTO> cancelAppointment(
            @PathVariable Long id,
            @RequestParam(defaultValue = "Cancelled by user") String reason
            ) {
        return ResponseEntity.ok(appointmentService.cancelAppointment(id, reason));
    }

    @PatchMapping("/{id}/no-show")
    public ResponseEntity<AppointmentResponseDTO> markNoShow(@PathVariable Long id) {
        return ResponseEntity.ok(appointmentService.markNoShow(id));
    }
}
