package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DepartmentResponseDTO {
    private Long id;
    private String name;
    private String floorName;
    private Boolean isActive;
    private List<DoctorSummaryDTO> doctors;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DoctorSummaryDTO {
        private Long id;
        private String fullName;
        private String specialization;
        private BigDecimal consultationFee;
    }
}
