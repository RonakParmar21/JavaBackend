package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.common.PagedResponse;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.request.DoctorRequestDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response.DoctorResponseDTO;

import java.util.List;

public interface DoctorService {
    DoctorResponseDTO createDoctor(DoctorRequestDTO createDoctor);
    PagedResponse<DoctorResponseDTO> getAllDoctors(int page, int size, String sortBy, String search);
    DoctorResponseDTO getDoctorById(Long id);
    PagedResponse<DoctorResponseDTO> getDoctorsByDepartmentId(Long departmentId, int page, int size, String sortBy, String search);
    List<DoctorResponseDTO> getDoctorsByDepartmentName(String departmentName);
    PagedResponse<DoctorResponseDTO> searchDoctorsBySpecialization(String specialization, int page, int size, String sortBy, String search);
    DoctorResponseDTO updateDoctor(Long id, DoctorRequestDTO updateExistingDoctor);
    void softDeleteDoctor(Long id);
}
