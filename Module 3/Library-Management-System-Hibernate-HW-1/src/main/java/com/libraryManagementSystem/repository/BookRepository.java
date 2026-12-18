package com.libraryManagementSystem.repository;

import com.libraryManagementSystem.entity.BookEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<BookEntity, Long> {
    Optional<BookEntity> findByIsbn(String isbn);
    boolean existsByIsbn(String isbn);
    List<BookEntity> findByTitleContainingIgnoreCase(String title);
    List<BookEntity> findByPublishDateAfter(LocalDate date);

    @Query("select b from BookEntity b join fetch b.author join fetch b.category where b.author.id = :authorId")
    List<BookEntity> findAllByAuthorId(@Param("authorId") Long authorId);

    // single book fetch with parent relationships resolved in one query
    @Query("select b from BookEntity b join fetch b.author join fetch b.category where b.id = :id")
    Optional<BookEntity> findByIdWithDetails(@Param("id") Long id);

    // paginated catalog listing with countquery so spring data pagable works with join fetch
    @Query(
            value = "select b from BookEntity b join fetch b.author join fetch b.category",
            countQuery = "select count(b) from BookEntity b"
    )
    Page<BookEntity> findAllWithDetails(Pageable pageable);

    // find by avaialbe copies greater than
    List<BookEntity> findByAvailableCopiesGreaterThan(Integer count);
}
