package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class HostelStudentDTO {

    private Long id;

    @NotBlank(message = "Name cannot be empty.")
    @Size(min = 3, max = 10, message = "Number of character for name between 3 to 10.")
    private String name;

    @NotBlank(message = "Email cannot be blank.")
    @Email(message = "Email must be type of email.")
    private String email;

    @NotEmpty(message = "Age must be number.")
    @Size(min = 5, max = 30, message = "Age must be between 5 to 30.")
    private Integer age;

    @Past(message = "Date of birth must be past.")
    private LocalDate dob;

    @AssertTrue(message = "Student must be active.")
    private Boolean isActive;

    @CreationTimestamp
    private LocalDate createdAt;
}
