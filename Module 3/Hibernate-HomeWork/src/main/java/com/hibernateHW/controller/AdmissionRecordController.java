package com.hibernateHW.controller;

import com.hibernateHW.entity.AdmissionRecordEntity;
import com.hibernateHW.service.AdmissionRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api/admission-records")
@RequiredArgsConstructor
public class AdmissionRecordController {
    private final AdmissionRecordService admissionRecordService;

    @GetMapping(path = "/{id}")
    public ResponseEntity<AdmissionRecordEntity> getRecordById(@PathVariable Long id) {
        return  ResponseEntity.ok(admissionRecordService.getAdmissionRecordById(id));
    }

    @PatchMapping(path = "/{id}/fees")
    public ResponseEntity<AdmissionRecordEntity> updateFees(@PathVariable Long id, @RequestParam Integer fees) {
        return ResponseEntity.ok(admissionRecordService.updateFees(id, fees));
    }
}
