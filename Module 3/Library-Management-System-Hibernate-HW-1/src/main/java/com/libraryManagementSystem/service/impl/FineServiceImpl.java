package com.libraryManagementSystem.service.impl;

import com.libraryManagementSystem.dto.request.FinePaymentRequestDTO;
import com.libraryManagementSystem.dto.response.FineResponseDTO;
import com.libraryManagementSystem.entity.FineEntity;
import com.libraryManagementSystem.entity.MemberEntity;
import com.libraryManagementSystem.entity.type.FineStatus;
import com.libraryManagementSystem.exception.ResourceNotFoundException;
import com.libraryManagementSystem.repository.FineRepository;
import com.libraryManagementSystem.repository.MemberRepository;
import com.libraryManagementSystem.service.FineService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FineServiceImpl implements FineService {
    private final FineRepository fineRepository;
    private final MemberRepository memberRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<FineResponseDTO> getUnpaidFines() {
        return fineRepository.findByPaidStatusWithDetails(FineStatus.UNPAID)
                .stream()
                .map(fineStatus -> modelMapper.map(fineStatus, FineResponseDTO.class))
                .toList();
    }

    @Override
    public List<FineResponseDTO> getFinesByMember(Long memberId) {
        MemberEntity existingMember = memberRepository.findById(memberId)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with id: " + memberId));

        return fineRepository.findByMemberIdWithDetails(memberId)
                .stream()
                .map(fine -> modelMapper.map(fine, FineResponseDTO.class))
                .toList();
    }

    @Override
    public FineResponseDTO settleFine(Long fineId, FinePaymentRequestDTO requestDTO) {
        FineEntity fine = fineRepository.findByIdWithDetails(fineId)
                .orElseThrow(() -> new ResourceNotFoundException("Fine not found with id: " + fineId));

        if (fine.getPaidStatus() != FineStatus.UNPAID)
            throw new IllegalArgumentException("Fine is already settled with status: " + fine.getPaidStatus());

        FineStatus newStatus = FineStatus.valueOf(requestDTO.getStatus().trim().toUpperCase());
        if (newStatus == FineStatus.UNPAID)
            throw new IllegalArgumentException("Status must be PAID or WAIVED.");

        fine.setPaidStatus(newStatus);
        fine.setPaidDate(LocalDate.now());
        if (requestDTO.getRemarks() != null && !requestDTO.getRemarks().isBlank())
            fine.setRemarks(requestDTO.getRemarks().trim());

        return modelMapper.map(fineRepository.save(fine), FineResponseDTO.class);
    }
}
