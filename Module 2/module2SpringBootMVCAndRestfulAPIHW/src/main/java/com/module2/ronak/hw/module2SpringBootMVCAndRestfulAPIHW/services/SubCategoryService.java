package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.services;

import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.dto.SubCategoryDTO;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.entities.SubCategoryEntity;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.exceptions.ResourceNotFoundException;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.repositories.SubCategoryRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class SubCategoryService {
    private final SubCategoryRepository subCategoryRepository;
    private final ModelMapper modelMapper;

    public SubCategoryService(SubCategoryRepository subCategoryRepository, ModelMapper modelMapper) {
        this.subCategoryRepository = subCategoryRepository;
        this.modelMapper = modelMapper;
    }

    public SubCategoryDTO getSubCategoryById(Long id) {
        return subCategoryRepository.findById(id)
                .map(subCategoryEntity -> modelMapper.map(subCategoryEntity, SubCategoryDTO.class))
                .orElseThrow(() -> new ResourceNotFoundException("Sub category not found with id: " + id));
    }

    public List<SubCategoryDTO> getAllSubCategory() {
        return subCategoryRepository.findAll()
                .stream().map(subCategoryEntity -> modelMapper.map(subCategoryEntity, SubCategoryDTO.class))
                .collect(Collectors.toList());
    }

    public SubCategoryDTO createNewSubCategory(SubCategoryDTO inputedSubCategory) {
        SubCategoryEntity toSaveSubCategory = modelMapper.map(inputedSubCategory, SubCategoryEntity.class);
        toSaveSubCategory.setId(null);
        SubCategoryEntity savedSubCategory = subCategoryRepository.save(toSaveSubCategory);
        return modelMapper.map(savedSubCategory, SubCategoryDTO.class);
    }

    public void deleteSubCategoryById(Long id) {
        boolean exists = subCategoryRepository.existsById(id);
        if (!exists) throw new ResourceNotFoundException("Subcategory not found with id: " + id);
        subCategoryRepository.deleteById(id);
    }

    public SubCategoryDTO updateSubCategoryById(Long id, SubCategoryDTO inputedSubCategory) {
        SubCategoryEntity existingSubCategory = subCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subcategory not found with id: " + id));

        inputedSubCategory.setId(id);
        modelMapper.map(inputedSubCategory, existingSubCategory);

        SubCategoryEntity savedSubCategory = subCategoryRepository.save(existingSubCategory);
        return modelMapper.map(savedSubCategory, SubCategoryDTO.class);
    }

    public SubCategoryDTO partialUpdateSubCategoryById(Long id, Map<String, Object> updates) {
        SubCategoryEntity existingSubCategory = subCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subcategory not found with id: " + id));

        updates.forEach((field, val) -> {
            switch (field) {
                case "categoryName" -> existingSubCategory.setCategoryName((String) val);
                case "subCategoryName" -> existingSubCategory.setSubCategoryName((String) val);
                default -> {}
            }
        });

        SubCategoryEntity savedSubCategory = subCategoryRepository.save(existingSubCategory);
        return modelMapper.map(savedSubCategory, SubCategoryDTO.class);
    }
}