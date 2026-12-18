package com.libraryManagementSystem.dto.request;

import com.libraryManagementSystem.annotation.ValidCopyCount;
import com.libraryManagementSystem.annotation.ValidIsbn;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ValidCopyCount
public class BookRequestDTO {
    @NotBlank(message = "Book title is required.")
    @Size(max = 255, message = "Title cannot exceed 255 characters.")
    private String title;

    @NotBlank(message = "ISBN is required.")
    @ValidIsbn
    private String isbn;

    @Size(max = 150, message = "Publisher name cannot exceed 150 characters.")
    private String publisher;

    @NotNull(message = "Published date is required.")
    @PastOrPresent(message = "Published date cannot be in the future.")
    private LocalDate publishedDate;

    @Size(max = 50)
    private String edition;

    @NotBlank(message = "Language is required.")
    @Size(max = 50)
    private String language;

    @NotNull(message = "Price is required.")
    @DecimalMin(value = "0.0", inclusive = true, message = "Price cannot be negative.")
    @Digits(integer = 8, fraction = 2)
    private BigDecimal price;

    @NotNull(message = "Total copies count is required.")
    @Min(value = 1, message = "Total copies must be at least 1.")
    private Integer totalCopies;

    @NotNull(message = "Available copies count is required.")
    @Min(value = 0, message = "Available copies cannot be negative.")
    private Integer availableCopies;

    @NotNull(message = "Author ID is required.")
    @Positive(message = "Author ID must be a positive number.")
    private Long authorId;

    @NotNull(message = "Category ID is required.")
    @Positive(message = "Category ID must be a positive number.")
    private Long categoryId;
}
