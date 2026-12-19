package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.impl;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.common.PagedResponse;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.request.PatientRequestDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response.PatientResponseDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {
    @Override
    public PatientResponseDTO registerNewPatient(PatientRequestDTO newPatientDetails) {
        return null;
    }

    @Override
    public PagedResponse<PatientResponseDTO> getAllPatient(int page, int size, String sortBy, String search) {
        return null;
    }

    @Override
    public PatientResponseDTO getPatientById(Long id) {
        return null;
    }

    @Override
    public PatientResponseDTO updatePatient(Long id, PatientRequestDTO updateExistingPatient) {
        return null;
    }

    @Override
    public void softDeletePatient(Long id) {

    }
}
