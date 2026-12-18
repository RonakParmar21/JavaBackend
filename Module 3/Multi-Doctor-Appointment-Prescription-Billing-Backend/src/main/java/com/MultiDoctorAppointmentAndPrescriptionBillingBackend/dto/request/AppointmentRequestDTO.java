package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.request;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentRequestDTO {
    @NotNull(message = "Appointment date is reqruired.")
    @FutureOrPresent(message = "Appointment date must be either today or future.")
    private LocalDate appointmentDate;

    @NotNull(message = "Time slot is required.")
    private LocalTime timeSlot;

    @NotNull(message = "Doctor ID is required.")
    private Long doctorId;

    @NotNull(message = "Patient ID is required.")
    private Long patientId;
}
