package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DoctorResponseDTO {
    private Long id;
    private String fullName;
    private String specialization;
    private BigDecimal consultationFee;
    private Boolean isAvailable;
    private Long departmentId;
    private String departmentName;
    private List<AppointmentSummaryDTO> appointments;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AppointmentSummaryDTO {
        private Long id;
        private LocalDate appointmentDate;
        private LocalTime timeSlot;
        private String appointmentStatus;
    }
}
