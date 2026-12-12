package com.codingshuttle.jpaTutorial.jpaTuts.service;

import com.codingshuttle.jpaTutorial.jpaTuts.entities.Patient;
import com.codingshuttle.jpaTutorial.jpaTuts.repositories.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;

    @Transactional
    public void testPatientTransaction() {
        Patient p1 = patientRepository.findById(1L).orElseThrow();
        Patient p2 = patientRepository.findById(1L).orElseThrow();

        System.out.println(p1 + "  " +  p2);
        System.out.println(p1 == p2);
    }

    @Transactional
    public void deletePatient(Long patiendId) {
        Patient patient = patientRepository.findById(patiendId).orElseThrow();
        patientRepository.deleteById(patiendId);
    }
}
