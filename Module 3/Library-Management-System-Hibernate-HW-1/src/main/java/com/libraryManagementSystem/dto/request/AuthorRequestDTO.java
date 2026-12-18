package com.libraryManagementSystem.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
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
public class AuthorRequestDTO {
    @NotBlank(message = "Author name is required.")
    @Size(min = 2, max = 150, message = "Author name must be between 2 and 150 characters.")
    private String name;

    @NotBlank(message = "Author email is required.")
    @Email(message = "Please provide a valid email address.")
    @Size(max = 150)
    private String email;

    @Size(max = 80, message = "Nationality cannot exceed 150 characters.")
    private String nationality;

    @Past(message = "Date of birth must be in the past.")
    private LocalDate dateOfBirth;

    @Size(max = 2000, message = "Biography cannot exceed 2000 characters.s")
    private String biography;
}
