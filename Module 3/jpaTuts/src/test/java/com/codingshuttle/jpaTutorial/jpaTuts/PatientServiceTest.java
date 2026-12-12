package com.codingshuttle.jpaTutorial.jpaTuts;

import com.codingshuttle.jpaTutorial.jpaTuts.dto.BloodGroupStates;
import com.codingshuttle.jpaTutorial.jpaTuts.dto.CPatientInfo;
import com.codingshuttle.jpaTutorial.jpaTuts.dto.IPatientInfo;
import com.codingshuttle.jpaTutorial.jpaTuts.entities.Patient;
import com.codingshuttle.jpaTutorial.jpaTuts.repositories.PatientRepository;
import com.codingshuttle.jpaTutorial.jpaTuts.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientServiceTest {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatient() {
//        List<Patient> patientList = patientRepository.findAll();
//        List<CPatientInfo> patientList = patientRepository.getAllPatientsInfoConcrete();
//        List<BloodGroupStates> patientList = patientRepository.getBloodGroupStates();
//        for (var p: patientList) {
//            System.out.println(p);
//        }

//        int rowsAffected = patientRepository.updatePatientNameWithId("Anuj Sharma", 1L);
//        System.out.println("Row affected: " + rowsAffected);

//        patientService.testPatientTransaction();


        // N+1
        List<Patient> patientList = patientRepository.getAllPatientsWithAppointment();
        for (var p : patientList) {
            System.out.println(p);
        }
    }


}
