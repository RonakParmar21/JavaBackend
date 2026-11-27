package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.repositories;

import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.entities.BookStoreEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookStoreRepository extends JpaRepository<BookStoreEntity, Long> {
}
