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
public class StoreDTO {
    private Long id;

    @NotBlank(message = "Store name should not be empty.")
    @Size(min = 3, max = 50, message = "Character of store name should be between 3 to 50.")
    private String storeName;

    @Email(message = "Store email should be type of email.")
    @NotBlank(message = "Store email should not be empty.")
    private String storeEmail;

    @NotNull(message = "Total no of staff should not be null or zero.")
    @Min(value = 1, message = "Total no of staff should be minimum 1.")
    @Positive(message = "Total no of staff should be positive.")
    private Integer staffNo;

    @NotBlank(message = "City name should not be empty.")
    @Size(min = 2, max = 10, message = "Character of city name should be between 2 to 10.")
    private String city;

    @CreationTimestamp
    private LocalDate createdAt;
}
