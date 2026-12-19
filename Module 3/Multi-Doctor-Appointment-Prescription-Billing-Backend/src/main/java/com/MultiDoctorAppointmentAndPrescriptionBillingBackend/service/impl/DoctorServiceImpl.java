package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.impl;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.common.PagedResponse;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.request.DoctorRequestDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response.DoctorResponseDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {
    @Override
    public DoctorResponseDTO createDoctor(DoctorRequestDTO createDoctor) {
        return null;
    }

    @Override
    public PagedResponse<DoctorResponseDTO> getAllDoctors(int page, int size, String sortBy, String search) {
        return null;
    }

    @Override
    public DoctorResponseDTO getDoctorById(Long id) {
        return null;
    }

    @Override
    public PagedResponse<DoctorResponseDTO> getDoctorsByDepartmentId(Long departmentId, int page, int size, String sortBy, String search) {
        return null;
    }

    @Override
    public List<DoctorResponseDTO> getDoctorsByDepartmentName(String departmentName) {
        return List.of();
    }

    @Override
    public PagedResponse<DoctorResponseDTO> searchDoctorsBySpecialization(String specialization, int page, int size, String sortBy, String search) {
        return null;
    }

    @Override
    public DoctorResponseDTO updateDoctor(Long id, DoctorRequestDTO updateExistingDoctor) {
        return null;
    }

    @Override
    public void softDeleteDoctor(Long id) {

    }
}
