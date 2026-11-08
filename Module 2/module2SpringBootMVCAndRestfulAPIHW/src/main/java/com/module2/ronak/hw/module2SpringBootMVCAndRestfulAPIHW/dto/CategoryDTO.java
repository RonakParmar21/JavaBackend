package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CategoryDTO {
    private Long id;
    @NotBlank(message = "Category name required.")
    @Size(min = 3, max = 10)
    private String categoryName;
    @CreationTimestamp
    private LocalDate createdAt;
}
