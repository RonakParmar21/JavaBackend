package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.common.PagedResponse;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.request.DepartmentRequestDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response.DepartmentResponseDTO;

public interface DepartmentService {
    DepartmentResponseDTO createDepartment(DepartmentRequestDTO createNewDepartment);
    PagedResponse<DepartmentResponseDTO> getAllDepartments(int page, int size, String sortBy, String search);
    DepartmentResponseDTO getDepartmentById(Long id);
    DepartmentResponseDTO updateDepartment(Long id, DepartmentRequestDTO updatedDepartment);
    void softDeleteDepartment(Long id);

}
