package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.request;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.annotation.ValidPhoneNumber;
import jakarta.validation.constraints.Email;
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
public class PatientRequestDTO {
    @NotBlank(message = "Patient full name is required.")
    @Size(min = 2, max = 100, message = "Patient name must be between 2 and 100 characters.")
    private String fullName;

    @NotBlank(message = "Phone number is required.")
    @ValidPhoneNumber
    private String phoneNo;

    @NotBlank(message = "Patient email is required.")
    @Size(min = 7, max = 100, message = "Patient email must be between 7 and 100 characters.")
    @Email
    private String email;

    private Boolean isActive;
}
