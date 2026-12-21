package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.repository;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.Department;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    /*
    - check if a department already exists by its exact name
    - get all active departments with pagination
    - search active departments whose name contains given keyword
    - get a single active department by id along with its list of doctors (join fetch)
     */

    boolean existsByNameIgnoreCase(String name);
    Page<Department> findByIsActiveTrue(Pageable pageable);
    Page<Department> findByIsActiveTrueAndNameContainingIgnoreCase(String keyword, Pageable pageable);

    @Query("""
            SELECT DISTINCT d FROM Department d
            LEFT JOIN FETCH d.doctors doc
            WHERE d.id = :id AND d.isActive = true
            """)
    Optional<Department> findActiveByIdWithDoctors(@Param("id") Long departmentId);
    Optional<Department> findByIdAndIsActiveTrue(Long id);
}
