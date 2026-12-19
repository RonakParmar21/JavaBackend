package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.common.PagedResponse;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.request.PatientRequestDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response.PatientResponseDTO;

public interface PatientService {
    PatientResponseDTO registerNewPatient(PatientRequestDTO newPatientDetails);
    PagedResponse<PatientResponseDTO> getAllPatient(int page, int size, String sortBy, String search);
    PatientResponseDTO getPatientById(Long id);
    PatientResponseDTO updatePatient(Long id, PatientRequestDTO updateExistingPatient);
    void softDeletePatient(Long id);
}
