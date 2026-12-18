package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DoctorRequestDTO {
    @NotBlank(message = "Doctor full name is required.")
    @Size(max = 255, message = "Full name cannot exceed 255 characters.")
    private String fullName;

    @NotBlank(message = "Specialization is required.")
    @Size(max = 255, message = "Specialization cannot exceed 255 characters.")
    private String specialization;

    @NotNull(message = "Consultation fee is required.")
    @DecimalMin(value = "0.0", inclusive = true, message = "Consultation fee cannot be negative.")
    @Digits(integer = 8, fraction = 2)
    private BigDecimal consultationFee;

    private Boolean isAvailable;

    @NotNull(message = "Department ID is required.")
    @Positive(message = "Department ID must be positive number.")
    private Long departmentId;
}
