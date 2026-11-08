package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "students")
public class StudentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private Integer age;
    private LocalDate dob;
    private Boolean isActive;
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDate createdAt;
}
