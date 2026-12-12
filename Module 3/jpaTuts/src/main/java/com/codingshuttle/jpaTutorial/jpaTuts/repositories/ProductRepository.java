package com.codingshuttle.jpaTutorial.jpaTuts.repositories;

import com.codingshuttle.jpaTutorial.jpaTuts.entities.ProductEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
    List<ProductEntity> findByTitle(String title);
    List<ProductEntity> findByCreatedAtAfter(LocalDateTime after);

    List<ProductEntity> findByQuantityAndPrice(int quantity, BigDecimal price);
    List<ProductEntity> findByQuantityGreaterThanAndPriceLessThan(int qty, BigDecimal price);
    List<ProductEntity> findByQuantityGreaterThanOrPriceLessThan(int qty, BigDecimal price);
    List<ProductEntity> findByTitleLike(String title);
    List<ProductEntity> findByTitleContainingIgnoreCase(String title);
//    Optional<ProductEntity> findByTitleAndPrice(String title, BigDecimal price);

    @Query("SELECT e FROM ProductEntity e WHERE e.title=:title AND e.price=:price")
    Optional<ProductEntity> findByTitleAndPrice(String title, BigDecimal price);


//    SORTING METHODS
    List<ProductEntity> findByTitleOrderByPrice(String title);
    List<ProductEntity> findByOrderByPrice();
    List<ProductEntity> findByOrderByTitle();

    List<ProductEntity> findBy(Sort sort);
    List<ProductEntity> findByTitle(String title, Pageable pageable);
    List<ProductEntity> findByTitleContainingIgnoreCase(String title, Pageable pageable);
}
