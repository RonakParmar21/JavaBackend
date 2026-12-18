package com.libraryManagementSystem.service;

import com.libraryManagementSystem.dto.request.FinePaymentRequestDTO;
import com.libraryManagementSystem.dto.response.FineResponseDTO;

import java.util.List;

public interface FineService {
    List<FineResponseDTO> getUnpaidFines();
    List<FineResponseDTO> getFinesByMember(Long memberId);
    FineResponseDTO settleFine(Long fineId, FinePaymentRequestDTO requestDTO);
}
