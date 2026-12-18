package com.libraryManagementSystem.dto.response;

import com.libraryManagementSystem.entity.type.MemberStatus;
import com.libraryManagementSystem.entity.type.MembershipType;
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
public class MemberResponseDTO {
    private Long id;
    private String membershipCode;
    private String fullName;
    private String email;
    private String phone;
    private String address;
    private MembershipType membershipType;
    private MemberStatus status;
    private Integer maxBooksAllowed;
    private Integer activeBorrowedCount;
    private LocalDate joinedDate;
    private LocalDate expiryDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
