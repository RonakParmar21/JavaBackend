package com.libraryManagementSystem.dto.request;

import com.libraryManagementSystem.annotation.ValidEnum;
import com.libraryManagementSystem.entity.type.FineStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FinePaymentRequestDTO {
    @NotBlank(message = "Status is required.")
    @ValidEnum(enumClass = FineStatus.class, message = "Status must be PAID or WAIVED.")
    private String status;

    @Size(max = 300, message = "Remarks cannot exceed 300 characters.")
    private String remarks;
}
