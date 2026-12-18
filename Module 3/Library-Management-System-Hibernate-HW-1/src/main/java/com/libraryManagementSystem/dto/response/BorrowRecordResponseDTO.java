package com.libraryManagementSystem.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.libraryManagementSystem.entity.type.BorrowStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BorrowRecordResponseDTO {
    private Long id;
    private Long bookId;
    private String bookTitle;
    private String bookIsbn;
    private Long memberId;
    private String memberName;
    private String membershipCode;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private Integer renewalCount;
    private BorrowStatus status;
    private FineResponseDTO fine;
    private LocalDateTime createdAt;
}
