package com.libraryManagementSystem.service.impl;

import com.libraryManagementSystem.dto.request.CategoryRequestDTO;
import com.libraryManagementSystem.dto.response.CategoryResponseDTO;
import com.libraryManagementSystem.entity.CategoryEntity;
import com.libraryManagementSystem.exception.ConflictException;
import com.libraryManagementSystem.exception.ResourceNotFoundException;
import com.libraryManagementSystem.repository.CategoryRepository;
import com.libraryManagementSystem.service.CategoryService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    @Override
    public CategoryResponseDTO createCategory(CategoryRequestDTO categoryRequestDTO) {
        if (categoryRepository.existsByNameIgnoreCase(categoryRequestDTO.getName().trim())) {
            throw new ConflictException("Category already exists: " + categoryRequestDTO.getName().trim());
        }

        CategoryEntity categoryEntity = modelMapper.map(categoryRequestDTO, CategoryEntity.class);
        categoryEntity.setId(null);
        categoryEntity.setName(cleanString(categoryRequestDTO.getName()));
        categoryEntity.setDescription(cleanString(categoryRequestDTO.getDescription()));
        categoryEntity.setShelfLocation(cleanString(categoryRequestDTO.getShelfLocation()));

        return modelMapper.map(categoryRepository.save(categoryEntity), CategoryResponseDTO.class);
    }

    @Override
    public List<CategoryResponseDTO> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(categoryEntity -> modelMapper.map(categoryEntity, CategoryResponseDTO.class))
                .toList();
    }

    @Override
    public CategoryResponseDTO getCategoryById(Long id) {
        CategoryEntity existingCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
        return modelMapper.map(existingCategory, CategoryResponseDTO.class);
    }

    @Override
    @Transactional
    public CategoryResponseDTO updateCategory(Long id, CategoryRequestDTO categoryRequestDTO) {
        CategoryEntity existingCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));

        if (!existingCategory.getName().equalsIgnoreCase(categoryRequestDTO.getName().trim())
                && categoryRepository.existsByNameIgnoreCase(categoryRequestDTO.getName().trim())) {
            throw new ConflictException("Category name already in use: " + categoryRequestDTO.getName().trim());
        }

        modelMapper.map(categoryRequestDTO, existingCategory);
        existingCategory.setId(id);
        existingCategory.setName(categoryRequestDTO.getName().trim());

        return modelMapper.map(categoryRepository.save(existingCategory), CategoryResponseDTO.class);
    }

    @Override
    public void deleteCategory(Long id) {
        CategoryEntity existingCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));

        long totalLinkedBooks = categoryRepository.countBooksByCategoryId(id);
        if (totalLinkedBooks > 0)
            throw new IllegalArgumentException("Cannot delete category: " + existingCategory.getName() + " because " + totalLinkedBooks + " book(s) are still assined to it.");

        categoryRepository.delete(existingCategory);

    }

    private String cleanString(String value) {
        return value == null ? null : value.trim();
    }
}
