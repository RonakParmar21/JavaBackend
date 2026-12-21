package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.impl;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.common.PagedResponse;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.request.DepartmentRequestDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response.DepartmentResponseDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.Department;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.exception.BadRequestException;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.exception.ResourceNotFoundException;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.repository.DepartmentRepository;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.DepartmentService;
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
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public DepartmentResponseDTO createDepartment(DepartmentRequestDTO createNewDepartment) {
        if (departmentRepository.existsByNameIgnoreCase(createNewDepartment.getName()))
            throw new BadRequestException("Department already exists with name: " + createNewDepartment.getName());

        Department department = modelMapper.map(createNewDepartment, Department.class);
        department.setIsActive(true);
        Department savedDepartment = departmentRepository.save(department);
        return modelMapper.map(savedDepartment, DepartmentResponseDTO.class);
    }

    @Override
    public PagedResponse<DepartmentResponseDTO> getAllDepartments(int page, int size, String sortBy, String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy != null && !sortBy.isBlank() ? sortBy : "id"));
        Page<Department> departmentPage;

        if (search != null && !search.isBlank())
            departmentPage = departmentRepository.findByIsActiveTrueAndNameContainingIgnoreCase(search.trim(), pageable);
        else
            departmentPage = departmentRepository.findByIsActiveTrue(pageable);

        List<DepartmentResponseDTO> content = departmentPage.getContent().stream()
//                .map(department -> modelMapper.map(department, DepartmentResponseDTO.class))
                .map(department -> DepartmentResponseDTO.builder()
                        .id(department.getId())
                        .name(department.getName())
                        .floorName(department.getFloorName())
                        .isActive(department.getIsActive())
                        .createdAt(department.getCreatedAt())
                        .updatedAt(department.getUpdatedAt())
                        .build()
                )
                .toList();

        return new PagedResponse<>(
                content,
                departmentPage.getNumber(),
                departmentPage.getSize(),
                departmentPage.getTotalElements(),
                departmentPage.getTotalPages(),
                departmentPage.isLast()
        );
    }

    @Override
    public DepartmentResponseDTO getDepartmentById(Long id) {
        Department department = departmentRepository.findActiveByIdWithDoctors(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
        return modelMapper.map(department, DepartmentResponseDTO.class);
    }

    @Override
    @Transactional
    public DepartmentResponseDTO updateDepartment(Long id, DepartmentRequestDTO updatedDepartment) {
        Department department = findActiveDepartment(id);

        if (!department.getName().equalsIgnoreCase(updatedDepartment.getName())
                && departmentRepository.existsByNameIgnoreCase(updatedDepartment.getName()))
            throw new BadRequestException("Another department already exists with name: " + updatedDepartment.getName());

        department.setName(updatedDepartment.getName());
        department.setFloorName(updatedDepartment.getFloorName());
        if (updatedDepartment.getIsActive() != null)
            department.setIsActive(updatedDepartment.getIsActive());

        Department savedDepartment = departmentRepository.save(department);

        return modelMapper.map(savedDepartment, DepartmentResponseDTO.class);
    }

    @Override
    @Transactional
    public void softDeleteDepartment(Long id) {
        Department isDepartmentExists = findActiveDepartment(id);
        isDepartmentExists.setIsActive(false);
        departmentRepository.save(isDepartmentExists);
    }

    private Department findActiveDepartment(Long id) {
        return departmentRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
    }
}
