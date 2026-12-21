package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.impl;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.common.PagedResponse;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.request.DoctorRequestDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response.DoctorResponseDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.Department;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.Doctor;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.exception.ResourceNotFoundException;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.repository.DepartmentRepository;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.repository.DoctorRepository;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    @Transactional
    public DoctorResponseDTO createDoctor(DoctorRequestDTO createDoctor) {
        Department isDepartmentExists = departmentRepository.findByIdAndIsActiveTrue(createDoctor.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + createDoctor.getDepartmentId()));

        Doctor doctor = new Doctor();
        doctor.setFullName(createDoctor.getFullName());
        doctor.setSpecialization(createDoctor.getSpecialization());
        doctor.setConsultationFee(createDoctor.getConsultationFee());
        doctor.setIsAvailable(createDoctor.getIsAvailable() != null ? createDoctor.getIsAvailable() : true);
        doctor.setDepartment(isDepartmentExists);

        Doctor saved = doctorRepository.save(doctor);
        return toDTO(saved);
    }

    @Override
    public PagedResponse<DoctorResponseDTO> getAllDoctors(int page, int size, String sortBy, String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy != null && !sortBy.isBlank() ? sortBy : "id"));
        Page<Doctor> doctorPage;

        if (search != null && !search.isBlank()) {
            doctorPage = doctorRepository.findBySpecializationContainingIgnoreCaseAndIsAvailableTrue(search.trim(), pageable);
        } else {
            doctorPage = doctorRepository.findByIsAvailableTrue(pageable);
        }

        return buildPagedResponse(doctorPage);
    }

    @Override
    public DoctorResponseDTO getDoctorById(Long id) {
        Doctor doctor = findAvailableDoctor(id);
        return toDTO(doctor);
    }

    @Override
    public PagedResponse<DoctorResponseDTO> getDoctorsByDepartmentId(Long departmentId, int page, int size, String sortBy, String search) {
        departmentRepository.findByIdAndIsActiveTrue(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + departmentId));

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy != null && !sortBy.isBlank() ? sortBy : "id"));
        Page<Doctor> doctorPage = doctorRepository.findByDepartmentIdAndIsAvailableTrue(departmentId, pageable);
        return buildPagedResponse(doctorPage);
    }

    @Override
    public List<DoctorResponseDTO> getDoctorsByDepartmentName(String departmentName) {
        return doctorRepository.findByDepartmentNameIgnoreCaseAndIsAvailableTrue(departmentName)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public PagedResponse<DoctorResponseDTO> searchDoctorsBySpecialization(String specialization, int page, int size, String sortBy, String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy != null && !sortBy.isBlank() ? sortBy : "id"));
        String searchKeyword = (specialization != null && !specialization.isBlank()) ? specialization.trim() : search;
        Page<Doctor> doctorPage = doctorRepository.findBySpecializationContainingIgnoreCaseAndIsAvailableTrue(
                searchKeyword != null ? searchKeyword : "", pageable);
        return buildPagedResponse(doctorPage);
    }

    @Override
    @Transactional
    public DoctorResponseDTO updateDoctor(Long id, DoctorRequestDTO updateExistingDoctor) {
        Doctor doctor = findAvailableDoctor(id);
        if (!doctor.getDepartment().getId().equals(updateExistingDoctor.getDepartmentId())) {
            Department department = departmentRepository.findByIdAndIsActiveTrue(updateExistingDoctor.getDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + updateExistingDoctor.getDepartmentId()));
            doctor.setDepartment(department);
        }

        doctor.setFullName(updateExistingDoctor.getFullName());
        doctor.setSpecialization(updateExistingDoctor.getSpecialization());
        doctor.setConsultationFee(updateExistingDoctor.getConsultationFee());
        if (updateExistingDoctor.getIsAvailable() != null) {
            doctor.setIsAvailable(updateExistingDoctor.getIsAvailable());
        }

        Doctor savedDoctor = doctorRepository.save(doctor);
        return toDTO(savedDoctor);
    }

    @Override
    @Transactional
    public void softDeleteDoctor(Long id) {
        Doctor doctor = findAvailableDoctor(id);
        doctor.setIsAvailable(false);
        doctorRepository.save(doctor);
    }

    private Doctor findAvailableDoctor(Long id) {
        return doctorRepository.findByIdAndIsAvailableTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));
    }

    private PagedResponse<DoctorResponseDTO> buildPagedResponse(Page<Doctor> page) {
        List<DoctorResponseDTO> content = page.getContent().stream()
                .map(this::toDTO)
                .toList();

        return new PagedResponse<>(
                content,
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isLast()
        );
    }

    private DoctorResponseDTO toDTO(Doctor doc) {
        return DoctorResponseDTO.builder()
                .id(doc.getId())
                .fullName(doc.getFullName())
                .specialization(doc.getSpecialization())
                .consultationFee(doc.getConsultationFee())
                .isAvailable(doc.getIsAvailable())
                .departmentId(doc.getDepartment() != null ? doc.getDepartment().getId() : null)
                .departmentName(doc.getDepartment() != null ? doc.getDepartment().getName() : null)
                .createdAt(doc.getCreatedAt())
                .updatedAt(doc.getUpdatedAt())
                .build();
    }
}