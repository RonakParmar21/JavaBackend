package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentRequestDTO {
    @NotBlank(message = "Department name is required.")
    @Size(min = 2, max = 100, message = "Department name must be between 2 and 150 characters.")
    private String name;

    @NotBlank(message = "Floor name is required.")
    @Size(min = 2, max = 50, message = "Floor name of department must be between 2 and 150 characters.")
    private String floorName;

    private Boolean isActive;
}
