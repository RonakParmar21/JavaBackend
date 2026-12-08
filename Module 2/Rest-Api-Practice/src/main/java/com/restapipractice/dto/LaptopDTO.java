package com.restapipractice.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LaptopDTO {
    private Long id;

    @NotBlank(message = "Branch name should not be empty or null.")
    @Size(min = 2, max = 100, message = "Brand name must be between 2 and 100 characters.")
    private String brand;

    @NotBlank(message = "Model name should not be empty.")
    @Size(min = 2, max = 150, message = "Model name must be between 2 and 150 characters.")
    private String modelName;

    @NotBlank(message = "Process name shoudl not be empty or null.")
    @Size(min = 2, max = 150, message = "Process name must be between 2 and 150 characters.")
    private String processor;

    @NotNull(message = "Ram size is required.")
    @Min(value = 4, message = "Minimum ram size should be 4 GB.")
    @Max(value = 256, message = "Maximum ram size should be 256 GB.")
    private Integer ramSize;

    @NotNull(message = "Storage size is required.")
    @Positive(message = "Storage size should be positive.")
    private Integer storageSize;

    @NotBlank(message = "Storage type is required.")
    private String storageType;

    @NotNull(message = "Screen size is required.")
    @Positive(message = "Screen size should be positive.")
    @Digits(integer = 2, fraction = 1, message = "Storage size should be in the form of XX.X")
    private Double screenSize;

    @NotBlank(message = "Operating system is required.")
    private String operatingSystem;

    @Size(max = 150, message = "Graphics card name cannot exceed 150 characters.")
    private String graphicsCard;

    @Positive(message = "Battery capacity should be positive.")
    private Integer batteryCapacity;

    @Positive(message = "Laptop weight should be positive.")
    @Digits(integer = 2, fraction = 2, message = "Weight must have at most 2 integer digits and 2 decimal digits.")
    private Double weight;

    @NotBlank(message = "Color is required.")
    @Size(max = 50, message = "Character of color cannot exceed 50 characters.")
    private String color;

    @NotNull(message = "Price is required.")
    @Positive(message = "Price must be greater than zero.")
    @Digits(integer = 10, fraction = 2, message = "Price must have at most 10 integer digits and 2 decimal digits.s")
    private BigDecimal price;

    @NotNull(message = "Stock quantity is required.")
    @PositiveOrZero(message = "Stock quantity cannot be negative.")
    private Integer stockQuantity;

    @PastOrPresent(message = "Release date should be past or present.")
    private LocalDate releaseDate;

    @PositiveOrZero(message = "Warranty months cannot be negative.")
    private Integer warrantyMonth;

    @NotNull(message = "Availability status is required.")
    private Boolean isAvailable;

    @CreationTimestamp
    private LocalDate createdAt;

    @UpdateTimestamp
    private LocalDate updatedAt;
}
