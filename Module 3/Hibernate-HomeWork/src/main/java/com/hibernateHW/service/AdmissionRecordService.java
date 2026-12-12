package com.hibernateHW.service;

import com.hibernateHW.entity.AdmissionRecordEntity;

public interface AdmissionRecordService {
    AdmissionRecordEntity getAdmissionRecordById(Long id);
    AdmissionRecordEntity updateFees(Long recordId, Integer newFees);
}
