package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.common.PagedResponse;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.request.AppointmentRequestDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response.AppointmentResponseDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.type.AppointmentStatus;

import java.time.LocalDate;

public interface AppointmentService {
    AppointmentResponseDTO bookAppointment(AppointmentRequestDTO bookNewAppointment);
    PagedResponse<AppointmentResponseDTO> getAppointmentByDoctor(Long doctorId, int page, int size, String sortBy, String search);
    PagedResponse<AppointmentResponseDTO> getAppointmentByStatus(Long patientId, int page, int size, String sortBy, String search);
    PagedResponse<AppointmentResponseDTO> getAppointmentByStatusAndDate(AppointmentStatus appointmentStatus, LocalDate appointmentDate, int page, int size, String sortBy, String search);
    AppointmentResponseDTO completeAppointment(Long id);
    AppointmentResponseDTO cancelAppointment(Long id, String reason);
    AppointmentResponseDTO markNoShow(Long id);
}
