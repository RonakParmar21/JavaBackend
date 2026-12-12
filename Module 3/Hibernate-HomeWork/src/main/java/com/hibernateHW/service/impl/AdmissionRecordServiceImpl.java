package com.hibernateHW.service.impl;

import com.hibernateHW.entity.AdmissionRecordEntity;
import com.hibernateHW.repository.AdmissionRecordRepository;
import com.hibernateHW.service.AdmissionRecordService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdmissionRecordServiceImpl implements AdmissionRecordService {
    private final AdmissionRecordRepository admissionRecordRepository;

    @Override
    public AdmissionRecordEntity getAdmissionRecordById(Long id) {
        return admissionRecordRepository.findById(id).orElseThrow();
    }

    @Transactional
    @Override
    public AdmissionRecordEntity updateFees(Long recordId, Integer newFees) {
        AdmissionRecordEntity record = admissionRecordRepository.findById(recordId).orElseThrow();
        record.setFees(newFees);
        return record;
    }
}
