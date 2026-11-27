package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.services;

import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.dto.HostelStudentDTO;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.entities.HostelStudentEntity;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.exceptions.ResourceNotFoundException;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.repositories.HostelStudentRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class HostelStudentService {
    private final ModelMapper modelMapper;
    private final HostelStudentRepository hostelStudentRepository;

    public HostelStudentService(ModelMapper modelMapper, HostelStudentRepository hostelStudentRepository) {
        this.modelMapper = modelMapper;
        this.hostelStudentRepository = hostelStudentRepository;
    }

    public Optional<HostelStudentDTO> getHostelStudentById(Long id) {
        return hostelStudentRepository.findById(id).map(
                hostelStudentEntity -> modelMapper.map(hostelStudentEntity, HostelStudentDTO.class)
                );
    }

    public List<HostelStudentDTO> getAllHostelStudent() {
        List<HostelStudentEntity> hostelStudentEntityList = hostelStudentRepository.findAll();

        return hostelStudentEntityList
                .stream()
                .map(hostelStudentEntity -> modelMapper.map(hostelStudentEntity, HostelStudentDTO.class))
                .collect(Collectors.toList());
    }

    public HostelStudentDTO createNewHostelStudent(HostelStudentDTO hostelStudentDTO) {
        HostelStudentEntity toSaveHostelStudentEntity = modelMapper.map(hostelStudentDTO, HostelStudentEntity.class);
        HostelStudentEntity savedHostelStudentEntity = hostelStudentRepository.save(toSaveHostelStudentEntity);
        return modelMapper.map(savedHostelStudentEntity, HostelStudentDTO.class);
    }

    public boolean deleteHostelStudentById(Long hostelStudentId) {
        boolean exists = hostelStudentRepository.existsById(hostelStudentId);
        if (!exists) throw new ResourceNotFoundException("Hostel student not found.");
        hostelStudentRepository.deleteById(hostelStudentId);
        return true;
    }

    public HostelStudentDTO updateHostelStudentById(Long hostelStudentId, HostelStudentDTO hostelStudentDTO) {
        boolean exists = hostelStudentRepository.existsById(hostelStudentId);
        if (!exists) throw new ResourceNotFoundException("Hostel student not found.");

        HostelStudentEntity hostelStudentEntity = modelMapper.map(hostelStudentDTO, HostelStudentEntity.class);
        hostelStudentEntity.setId(hostelStudentId);
        HostelStudentEntity savedHostelStudentEntity = hostelStudentRepository.save(hostelStudentEntity);

        return modelMapper.map(savedHostelStudentEntity, HostelStudentDTO.class);
    }
}
