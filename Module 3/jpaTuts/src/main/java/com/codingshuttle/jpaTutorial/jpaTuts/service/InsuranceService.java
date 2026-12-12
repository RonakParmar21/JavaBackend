package com.codingshuttle.jpaTutorial.jpaTuts.service;

import com.codingshuttle.jpaTutorial.jpaTuts.entities.Insurance;
import com.codingshuttle.jpaTutorial.jpaTuts.entities.Patient;
import com.codingshuttle.jpaTutorial.jpaTuts.repositories.InsuranceRepository;
import com.codingshuttle.jpaTutorial.jpaTuts.repositories.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {
    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Insurance assignInsuranceToPatiend(Insurance insurance, Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(insurance); // dirty patient

        insurance.setPatient(patient); // optinal

        return insurance;
    }

    @Transactional
    public Insurance updateInsuranceOfAPatient(Insurance insurance, Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(insurance); // dirty patient

        insurance.setPatient(patient); // optinal

        return insurance;
    }

    @Transactional
    public Patient removeInsuranceOfAPatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(null); // dirty patient
        return patient;
    }
}
