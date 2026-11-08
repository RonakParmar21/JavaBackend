package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.services;

import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.dto.StudentDTO;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.entities.StudentEntity;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.exceptions.ResourceNotFoundException;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.repositories.StudentRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final ModelMapper modelMapper;
    private final StudentRepository studentRepository;

    public StudentService(ModelMapper modelMapper, StudentRepository studentRepository) {
        this.modelMapper = modelMapper;
        this.studentRepository = studentRepository;
    }

    public Optional<StudentDTO> getStudentById(Long id) {
        return studentRepository.findById(id).map(studentEntity -> modelMapper.map(studentEntity, StudentDTO.class));
    }

    public List<StudentDTO> getAllStudent() {
        List<StudentEntity> studentEntityList = studentRepository.findAll();

        return studentEntityList
                .stream()
                .map(studentEntity -> modelMapper.map(studentEntity, StudentDTO.class))
                .collect(Collectors.toList());
    }

    public StudentDTO createNewStudent(StudentDTO studentDTO) {
        StudentEntity toSaveStudentEntity = modelMapper.map(studentDTO, StudentEntity.class);
        StudentEntity savedStudentEntity = studentRepository.save(toSaveStudentEntity);
        return modelMapper.map(savedStudentEntity, StudentDTO.class);
    }

    public boolean deleteStudentById(Long studentId) {
        boolean exists = studentRepository.existsById(studentId);
        if (!exists) throw new ResourceNotFoundException("Student not found with id : " + studentId);
        studentRepository.deleteById(studentId);
        return true;
    }

    public StudentDTO updateStudentById(Long studentId, StudentDTO inputStudentDto) {
        boolean exists = studentRepository.existsById(studentId);
        if (!exists) throw new ResourceNotFoundException("Student not found with id : " + studentId);

        StudentEntity studentEntity = modelMapper.map(inputStudentDto, StudentEntity.class);
        studentEntity.setId(studentId);
        StudentEntity savedStudentEntity = studentRepository.save(studentEntity);

        return modelMapper.map(savedStudentEntity, StudentDTO.class);
    }
}
