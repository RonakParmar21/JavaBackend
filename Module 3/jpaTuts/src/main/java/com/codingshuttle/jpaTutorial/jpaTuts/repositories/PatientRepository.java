package com.codingshuttle.jpaTutorial.jpaTuts.repositories;

import com.codingshuttle.jpaTutorial.jpaTuts.dto.BloodGroupStates;
import com.codingshuttle.jpaTutorial.jpaTuts.dto.CPatientInfo;
import com.codingshuttle.jpaTutorial.jpaTuts.dto.IPatientInfo;
import com.codingshuttle.jpaTutorial.jpaTuts.entities.Patient;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    List<Patient> findByEmailContaining(String d);

//    @Query("select p.id, p.name, p.email from Patient p")
//    List<IPatientInfo> getAllPatientsInfo();

    @Query("select p.id as id, p.name as name, p.email as email from Patient p")
    List<IPatientInfo> getAllPatientsInfo();

    @Query("select new com.codingshuttle.jpaTutorial.jpaTuts.dto.CPatientInfo(p.id, p.name) from Patient p")
    List<CPatientInfo> getAllPatientsInfoConcrete();

    @Query("select new com.codingshuttle.jpaTutorial.jpaTuts.dto.BloodGroupStates(p.bloodGroup, COUNT(p)) from Patient p group by p.bloodGroup order by COUNT(p)")
    List<BloodGroupStates> getBloodGroupStates();

    @Transactional
    @Modifying
    @Query("update Patient p set p.name=:name where p.id=:id")
    int updatePatientNameWithId(@Param("name") String name, @Param("id") Long id);

    @Query("select p from Patient p LEFT JOIN FETCH p.appointments")
    List<Patient> getAllPatientsWithAppointment();
}
