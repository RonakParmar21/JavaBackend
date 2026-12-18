package com.libraryManagementSystem.repository;

import com.libraryManagementSystem.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<CategoryEntity, Long> {
    Optional<CategoryEntity> findByNameIgnoreCase(String name);
    boolean existsByNameIgnoreCase(String name);
    List<CategoryEntity> findByNameContainingIgnoreCase(String name);

    @Query("select count(b) from BookEntity b where b.category.id = :categoryId")
    long countBooksByCategoryId(@Param("categoryId") Long categoryId);
}
