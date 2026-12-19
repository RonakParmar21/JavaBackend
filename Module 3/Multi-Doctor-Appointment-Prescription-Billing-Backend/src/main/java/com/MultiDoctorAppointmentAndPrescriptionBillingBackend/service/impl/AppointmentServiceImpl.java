package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.impl;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.common.PagedResponse;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.request.AppointmentRequestDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response.AppointmentResponseDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.type.AppointmentStatus;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {
    @Override
    public AppointmentResponseDTO bookAppointment(AppointmentRequestDTO bookNewAppointment) {
        return null;
    }

    @Override
    public PagedResponse<AppointmentResponseDTO> getAppointmentByDoctor(Long doctorId, int page, int size, String sortBy, String search) {
        return null;
    }

    @Override
    public PagedResponse<AppointmentResponseDTO> getAppointmentByStatus(Long patientId, int page, int size, String sortBy, String search) {
        return null;
    }

    @Override
    public PagedResponse<AppointmentResponseDTO> getAppointmentByStatusAndDate(AppointmentStatus appointmentStatus, LocalDate appointmentDate, int page, int size, String sortBy, String search) {
        return null;
    }

    @Override
    public AppointmentResponseDTO completeAppointment(Long id) {
        return null;
    }

    @Override
    public AppointmentResponseDTO cancelAppointment(Long id, String reason) {
        return null;
    }

    @Override
    public AppointmentResponseDTO markNoShow(Long id) {
        return null;
    }
}
