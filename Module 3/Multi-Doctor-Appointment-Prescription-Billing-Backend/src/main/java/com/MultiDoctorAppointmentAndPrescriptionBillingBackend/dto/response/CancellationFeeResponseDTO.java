package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CancellationFeeResponseDTO {
    private Long id;
    private BigDecimal amount;
    private String reason;
    private String paidStatus;
    private Long appointmentId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
