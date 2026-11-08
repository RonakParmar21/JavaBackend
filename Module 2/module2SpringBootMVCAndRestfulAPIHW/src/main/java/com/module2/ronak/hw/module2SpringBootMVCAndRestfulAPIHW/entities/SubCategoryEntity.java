package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "subcategories")
public class SubCategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String categoryName;
    private String subCategoryName;
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDate createdAt;
    @CreationTimestamp
    private LocalDate updatedAt;
}
