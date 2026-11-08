package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.controllers;

import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.dto.CategoryDTO;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.services.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "/category")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping(path = "/{categoryId}")
    public ResponseEntity<CategoryDTO> getCategoryById(@PathVariable(name = "categoryId") Long id) {
        return ResponseEntity.ok(categoryService.getCategoryById(id));
    }

    @GetMapping
    public ResponseEntity<List<CategoryDTO>> getAllCategory() {
        return ResponseEntity.ok(categoryService.getALlCategory());
    }

    @PostMapping
    public ResponseEntity<CategoryDTO> createNewCategory(@RequestBody @Valid CategoryDTO newCategory) {
        return ResponseEntity.ok(categoryService.createNewCategory(newCategory));
    }

    @DeleteMapping(path = "/{categoryId}")
    public ResponseEntity<Void> deleteCategoryById(@PathVariable(name = "categoryId") Long id) {
        categoryService.deleteCategoryById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(path = "/{categoryId}")
    public ResponseEntity<CategoryDTO> updateExistingCategory(@RequestBody @Valid CategoryDTO categoryDTO, @PathVariable(name = "categoryId") Long id) {
        return ResponseEntity.ok(categoryService.updateCategoryById(id, categoryDTO));
    }

    @PatchMapping(path = "/{categoryId}")
    public ResponseEntity<CategoryDTO> partialUpdateCategory(@RequestBody Map<String, Object> updates, @PathVariable(name = "categoryId") Long id) {
        return ResponseEntity.ok(categoryService.partialUpdateCategory(id, updates));
    }
}
