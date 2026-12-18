package com.libraryManagementSystem.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookResponseDTO {
    private Long id;
    private String title;
    private String isbn;
    private String publisher;
    private LocalDate publishedDate;
    private String edition;
    private String language;
    private BigDecimal price;
    private Integer totalCopies;
    private Integer availableCopies;
    private Boolean available;

    private Long authorId;
    private String authorName;
    private Long categoryId;
    private String categoryName;
    private String shelfLocation;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
