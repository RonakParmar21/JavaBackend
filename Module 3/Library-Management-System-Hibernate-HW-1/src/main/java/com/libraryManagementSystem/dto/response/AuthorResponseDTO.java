package com.libraryManagementSystem.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AuthorResponseDTO {
    private Long id;
    private String name;
    private String email;
    private String nationality;
    private LocalDate dateOfBirth;
    private String biography;
    private Integer totalBooksCount;
    private List<BookSummaryDTO> books;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static  class BookSummaryDTO {
        private Long id;
        private String title;
        private String isbn;
        private LocalDate publishedDate;
        private Integer availableCopies;

    }
}
