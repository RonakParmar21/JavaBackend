package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.impl;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.common.PagedResponse;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.request.DepartmentRequestDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response.DepartmentResponseDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {
    @Override
    public DepartmentResponseDTO createDepartment(DepartmentRequestDTO createNewDepartment) {
        return null;
    }

    @Override
    public PagedResponse<DepartmentResponseDTO> getAllDepartments(int page, int size, String sortBy, String search) {
        return null;
    }

    @Override
    public DepartmentResponseDTO getDepartmentById(Long id) {
        return null;
    }

    @Override
    public DepartmentResponseDTO updateDepartment(Long id, DepartmentRequestDTO updatedDepartment) {
        return null;
    }

    @Override
    public void softDeleteDepartment(Long id) {

    }
}
