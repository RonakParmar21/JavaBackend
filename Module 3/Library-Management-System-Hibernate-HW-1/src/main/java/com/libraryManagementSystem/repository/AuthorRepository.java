package com.libraryManagementSystem.repository;

import com.libraryManagementSystem.entity.AuthorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<AuthorEntity, Long> {
    List<AuthorEntity> findByNameContainingIgnoreCase(String name);
    boolean existsByEmailIgnoreCase(String email);
    Optional<AuthorEntity> findByEmailIgnoreCase(String email);

    @Query("select distinct a from AuthorEntity a left join fetch a.books where a.id=:id")
    Optional<AuthorEntity> findByIdWithBooks(@Param("id") Long id);
}
