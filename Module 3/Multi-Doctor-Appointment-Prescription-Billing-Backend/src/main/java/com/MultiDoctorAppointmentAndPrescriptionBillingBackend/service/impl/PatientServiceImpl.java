package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.impl;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.common.PagedResponse;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.request.PatientRequestDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response.PatientResponseDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.Patient;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.exception.BadRequestException;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.exception.ResourceNotFoundException;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.repository.PatientRepository;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.PatientService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {
    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public PatientResponseDTO registerNewPatient(PatientRequestDTO newPatientDetails) {
        if (patientRepository.existsByEmailIgnoreCaseOrPhoneNo(newPatientDetails.getEmail(), newPatientDetails.getPhoneNo()))
            throw new BadRequestException("Patient already registered with this email or phone number.");

        Patient patient = modelMapper.map(newPatientDetails, Patient.class);
        patient.setIsActive(true);
        Patient savedPatient = patientRepository.save(patient);
        return modelMapper.map(savedPatient, PatientResponseDTO.class);
    }

    @Override
    public PagedResponse<PatientResponseDTO> getAllPatient(int page, int size, String sortBy, String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy != null && !sortBy.isBlank() ? sortBy : "id"));
        Page<Patient> patientPage;

        if (search != null && !search.isBlank())
            patientPage = patientRepository.findByIsActiveTrueAndFullNameContainingIgnoreCase(search.trim(), pageable);
        else
            patientPage = patientRepository.findByIsActiveTrue(pageable);

        List<PatientResponseDTO> allPatientDetails = patientPage.getContent().stream()
                .map(patient -> modelMapper.map(patient, PatientResponseDTO.class))
                .toList();

        return new PagedResponse<>(
                allPatientDetails,
                patientPage.getNumber(),
                patientPage.getSize(),
                patientPage.getTotalElements(),
                patientPage.getTotalPages(),
                patientPage.isLast()
        );
    }

    @Override
    public PatientResponseDTO getPatientById(Long id) {
        return modelMapper.map(findActivePatient(id), PatientResponseDTO.class);
    }

    @Override
    @Transactional
    public PatientResponseDTO updatePatient(Long id, PatientRequestDTO updateExistingPatient) {
        Patient patient = findActivePatient(id);
        if (!patient.getEmail().equalsIgnoreCase(updateExistingPatient.getEmail())
                && patientRepository.existsByEmailIgnoreCase(updateExistingPatient.getEmail()))
            throw new BadRequestException("Email " + updateExistingPatient.getEmail() + " already in use.");

        if (!patient.getPhoneNo().equals(updateExistingPatient.getPhoneNo())
                && patientRepository.existsByPhoneNo(updateExistingPatient.getPhoneNo()))
            throw new BadRequestException("Phone no " + updateExistingPatient.getPhoneNo() + " already in use.");

        patient.setFullName(updateExistingPatient.getFullName());
        patient.setEmail(updateExistingPatient.getEmail());
        patient.setPhoneNo(updateExistingPatient.getPhoneNo());

        Patient savedPatient = patientRepository.save(patient);
        return modelMapper.map(savedPatient, PatientResponseDTO.class);
    }

    @Override
    @Transactional
    public void softDeletePatient(Long id) {
        Patient patient = findActivePatient(id);
        patient.setIsActive(false);
        patientRepository.save(patient);
    }

    private Patient findActivePatient(Long id) {
        return patientRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("No active patient found with id: " + id));
    }
}
