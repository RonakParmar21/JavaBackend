package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.repository;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    /*
    - check if a department already exists by its exact name
    - get all active departments with pagination
    - search active departments whose name contains given keyword
    - get a single active department by id along with its list of doctors (join fetch)
     */
}
