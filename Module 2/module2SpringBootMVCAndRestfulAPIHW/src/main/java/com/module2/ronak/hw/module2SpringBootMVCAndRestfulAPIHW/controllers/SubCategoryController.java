package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.controllers;

import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.dto.SubCategoryDTO;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.services.SubCategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "/subcategories")
public class SubCategoryController {
    private final SubCategoryService subCategoryService;

    public SubCategoryController(SubCategoryService subCategoryService) {
        this.subCategoryService = subCategoryService;
    }

    @GetMapping
    public ResponseEntity<List<SubCategoryDTO>> getAllSubCategory() {
        return ResponseEntity.ok(subCategoryService.getAllSubCategory());
    }

    @GetMapping(path = "/{subCategoryId}")
    public ResponseEntity<SubCategoryDTO> getSubCategoryById(@PathVariable(name = "subCategoryId") Long id) {
        return ResponseEntity.ok(subCategoryService.getSubCategoryById(id));
    }

    @PostMapping
    public ResponseEntity<SubCategoryDTO> createNewSubCategory(@RequestBody @Valid SubCategoryDTO inputedSubCategory) {
        return ResponseEntity.ok(subCategoryService.createNewSubCategory(inputedSubCategory));
    }

    @DeleteMapping(path = "/{subCategoryId}")
    public ResponseEntity<Void> deleteSubCategoryById(@Valid @PathVariable(name = "subCategoryId") Long id) {
        subCategoryService.deleteSubCategoryById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(path = "/{subCategoryId}")
    public ResponseEntity<SubCategoryDTO> updateSubCategoryById(@Valid @RequestBody SubCategoryDTO inputedSubCategory, @PathVariable(name = "subCategoryId") Long id) {
        return ResponseEntity.ok(subCategoryService.updateSubCategoryById(id, inputedSubCategory));
    }

    @PatchMapping(path = "/{subCategoryId}")
    public ResponseEntity<SubCategoryDTO> partialUpdateSubCategoryById(@PathVariable(name = "subCategoryId") Long id, Map<String, Object> updates) {
        return ResponseEntity.ok(subCategoryService.partialUpdateSubCategoryById(id, updates));
    }
}
