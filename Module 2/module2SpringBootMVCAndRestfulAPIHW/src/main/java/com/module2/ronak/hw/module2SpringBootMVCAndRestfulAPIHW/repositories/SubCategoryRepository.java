package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.repositories;

import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.entities.SubCategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubCategoryRepository extends JpaRepository<SubCategoryEntity, Long> {
}
