package com.libraryManagementSystem.controller;

import com.libraryManagementSystem.dto.request.FinePaymentRequestDTO;
import com.libraryManagementSystem.dto.response.FineResponseDTO;
import com.libraryManagementSystem.service.FineService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/fines")
@RequiredArgsConstructor
public class FineController {
    private final FineService fineService;

    @GetMapping("/unpaid")
    public ResponseEntity<List<FineResponseDTO>> getUnpaidFines() {
        return ResponseEntity.ok(fineService.getUnpaidFines());
    }

    @GetMapping("/member/{id}")
    public ResponseEntity<List<FineResponseDTO>> getFinesByMember(@PathVariable Long id){
        return ResponseEntity.ok(fineService.getFinesByMember(id));
    }

    @PatchMapping("/{fineId}/settle")
    public ResponseEntity<FineResponseDTO> settleFine(
            @PathVariable Long fineId,
            @Valid @RequestBody FinePaymentRequestDTO finePaymentRequestDTO
            ) {
        return ResponseEntity.ok(fineService.settleFine(fineId, finePaymentRequestDTO));
    }
}
