package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.repository;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.Doctor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    /*
    - get all available doctors by department name
    - get all available doctors by department id with pagination
    - get doctors whose specialization contains a keyword
    - get doctors with a consultation fee less than or equal to a given amount
    - soft delete all doctors belonging to a given department id
     */

    Page<Doctor> findByIsAvailableTrue(Pageable pageable);
    Page<Doctor> findByDepartmentIdAndIsAvailableTrue(Long departmentId, Pageable pageable);
    Page<Doctor> findBySpecializationContainingIgnoreCaseAndIsAvailableTrue(String keyword, Pageable pageable);
    Page<Doctor> findByConsultationFeeLessThanEqualAndIsAvailableTrue(BigDecimal maxFee, Pageable pageable);
    List<Doctor> findByDepartmentNameIgnoreCaseAndIsAvailableTrue(String departmentName);

    @Modifying
    @Query("""
            UPDATE
                Doctor d
            SET
                d.isAvailable = false,
                d.updatedAt = CURRENT_TIMESTAMP
            WHERE
                d.department.id = :departmentId
           """)
    void deactivateAllByDepartmentId(@Param("departmentId") Long departmentId);
    Optional<Doctor> findByIdAndIsAvailableTrue(Long id);
}
