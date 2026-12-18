package com.libraryManagementSystem.dto.response;

import com.libraryManagementSystem.entity.type.FineStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.core.SpringVersion;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FineResponseDTO {
    private Long id;
    private Long borrowRecordId;
    private String bookTitle;
    private String memberName;
    private String membershipCode;
    private Integer overdueDays;
    private BigDecimal amount;
    private FineStatus paidStatus;
    private LocalDate paidDate;
    private String remarks;
    private LocalDateTime cratedAt;
}
