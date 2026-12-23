package com.codingshuttle.prodreadyfeature.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class EmployeeDTO {
    private Long id;

    private String name;

    private String email;

    private Integer age;

    private Double salary;

    private String role; // ADMIN, USER

    private LocalDate dateOfJoining;

    private Boolean isActive;
}
