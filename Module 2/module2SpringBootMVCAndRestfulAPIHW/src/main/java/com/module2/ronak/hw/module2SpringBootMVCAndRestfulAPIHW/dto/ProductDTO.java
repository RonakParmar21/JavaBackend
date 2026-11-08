package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {
    private Long Id;

    @NotBlank(message = "Product name should not be blank.")
    @Size(min = 3, max = 10, message = "Character in product name should be between 3 to 10.")
    private String productName;

    @NotNull(message = "Product quantity must be required.")
    @Min(value = 1, message = "Minimum quanity is required.")
    @Positive(message = "Quantity must be greater than 0.")
    private Integer qty;

    @NotNull(message = "Product price must be required.")
    @Positive(message = "Product price should be positive.")
    @Digits(integer = 6, fraction = 2, message = "Product price should be in the form of XXXXXX.XX")
    private Double price;

    @CreationTimestamp
    private LocalDate createdAt;
}
