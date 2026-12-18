package com.libraryManagementSystem.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BorrowRequestDTO {
    @NotNull(message = "Book ID is required.")
    @Positive(message = "Book ID must be positive.")
    private Long bookId;

    @NotNull(message = "Member ID is required.")
    @Positive(message = "Member ID must be positive.")
    private Long memberId;
}
