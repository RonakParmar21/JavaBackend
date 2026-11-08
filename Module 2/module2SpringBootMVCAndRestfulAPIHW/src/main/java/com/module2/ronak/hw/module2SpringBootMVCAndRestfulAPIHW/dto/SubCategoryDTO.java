package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SubCategoryDTO {
    private Long id;
    @NotBlank(message = "Category name should not be empty.")
    @Size(min = 3, max = 10)
    private String categoryName;

    @NotBlank(message = "Sub category name should not be empty.")
    @Size(min = 3, max = 10)
    private String subCategoryName;
    private LocalDate createdAt;
    private LocalDate updatedAt;
}
