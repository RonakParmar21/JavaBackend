package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.repositories;

import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.entities.HostelStudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HostelStudentRepository extends JpaRepository<HostelStudentEntity, Long> {
}
