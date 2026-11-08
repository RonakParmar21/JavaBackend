package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.services;

import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.dto.CategoryDTO;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.entities.CategoryEntity;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.exceptions.ResourceNotFoundException;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.repositories.CategoryRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    public CategoryService(CategoryRepository categoryRepository, ModelMapper modelMapper) {
        this.categoryRepository = categoryRepository;
        this.modelMapper = modelMapper;
    }

    public CategoryDTO getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .map(categoryEntity -> modelMapper.map(categoryEntity, CategoryDTO.class))
                .orElseThrow(() -> new ResourceNotFoundException("Category not found."));
    }

    public List<CategoryDTO> getALlCategory() {
        return categoryRepository.findAll()
                .stream().map(categoryEntity -> modelMapper.map(categoryEntity, CategoryDTO.class))
                .collect(Collectors.toList());
    }

    public CategoryDTO createNewCategory(CategoryDTO inputNewCategory) {
        CategoryEntity toSaveCategory = modelMapper.map(inputNewCategory, CategoryEntity.class);
        toSaveCategory.setId(null);
        CategoryEntity savedCategory = categoryRepository.save(toSaveCategory);
        return modelMapper.map(savedCategory, CategoryDTO.class);
    }

    public void deleteCategoryById(Long id) {
        boolean exists = categoryRepository.existsById(id);
        if (!exists) throw new ResourceNotFoundException("Category not found with id: " + id);
        categoryRepository.deleteById(id);
    }

    public CategoryDTO updateCategoryById(Long id, CategoryDTO categoryData) {
        CategoryEntity existingCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));

        categoryData.setId(id);
        modelMapper.map(categoryData, existingCategory);

        CategoryEntity savedCategory = categoryRepository.save(existingCategory);
        return modelMapper.map(savedCategory, CategoryDTO.class);
    }

    public CategoryDTO partialUpdateCategory(Long id, Map<String, Object> updates) {
        CategoryEntity existingCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));

        updates.forEach((field, val) -> {
            switch (field) {
                case "categoryName" -> existingCategory.setCategoryName((String) val);
                default -> {}
            }
        });

        CategoryEntity savedCategory = categoryRepository.save(existingCategory);
        return modelMapper.map(savedCategory, CategoryDTO.class);
    }
}
