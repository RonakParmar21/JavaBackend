package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.controller;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response.CancellationFeeResponseDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.type.PaidStatus;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.CancellationFeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/cancellation-fees")
@RequiredArgsConstructor
public class CancellationFeeController {
    private final CancellationFeeService cancellationFeeService;

    @GetMapping("/appointment/{appintmentId}")
    public ResponseEntity<CancellationFeeResponseDTO> getFeeByAppointmentId(@PathVariable Long appointmentId) {
        return ResponseEntity.ok(cancellationFeeService.getFeeByAppointmentId(appointmentId));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<CancellationFeeResponseDTO>> getFeesByPatientAndStatus(
            @PathVariable Long patientId,
            @RequestParam PaidStatus paidStatus
            ) {
        return ResponseEntity.ok(cancellationFeeService.getFeesByPatientAndStatus(patientId, paidStatus));
    }

    @GetMapping("/patient/{patientId}/unpaid-total")
    public ResponseEntity<BigDecimal> getTotalUnpaidFeesByPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(cancellationFeeService.getTotalUnpaidFeesByPatient(patientId));
    }

    @PatchMapping("/{feeId}/pay")
    public ResponseEntity<CancellationFeeResponseDTO> payFee(@PathVariable Long feeId) {
        return ResponseEntity.ok(cancellationFeeService.payFee(feeId));
    }

    @PatchMapping("/{feeId}/waive")
    public ResponseEntity<CancellationFeeResponseDTO> waiveFee(
            @PathVariable Long feeId,
            @RequestParam String reason
    ) {
        return ResponseEntity.ok(cancellationFeeService.waiveFee(feeId, reason));
    }
 }
