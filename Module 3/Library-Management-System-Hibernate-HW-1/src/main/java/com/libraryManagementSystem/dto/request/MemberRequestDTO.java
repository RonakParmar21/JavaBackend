package com.libraryManagementSystem.dto.request;

import com.libraryManagementSystem.annotation.ValidEnum;
import com.libraryManagementSystem.annotation.ValidPhoneNumber;
import com.libraryManagementSystem.entity.type.MembershipType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MemberRequestDTO {
    @NotBlank(message = "Full name is required.")
    @Size(min = 2, max = 150)
    private String fullName;

    @NotBlank(message = "Email is required.")
    @Email(message = "Please provide valid email address.")
    @Size(max = 150)
    private String email;

    @NotBlank(message = "Phone number is required.")
    @ValidPhoneNumber
    private String phone;

    @Size(max = 5000)
    private String address;

    @NotBlank(message = "Membership type is required.")
    @ValidEnum(enumClass = MembershipType.class, message = "Membership type must be STUDENT, FACULTY or PUBLIC.")
    private String membershipType;

    @Future(message = "Expiry date must be in the future.")
    private LocalDate expiryDate;
}
