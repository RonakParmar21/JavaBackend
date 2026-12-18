package com.libraryManagementSystem.controller;

import com.libraryManagementSystem.dto.request.BorrowRequestDTO;
import com.libraryManagementSystem.dto.response.BorrowRecordResponseDTO;
import com.libraryManagementSystem.service.BorrowService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/borrow")
@RequiredArgsConstructor
public class BorrowController {
    private final BorrowService borrowService;

    @PostMapping("/issue")
    public ResponseEntity<BorrowRecordResponseDTO> issueBook(@Valid @RequestBody BorrowRequestDTO borrowRequestDTO) {
        return new ResponseEntity<>(borrowService.issueBook(borrowRequestDTO), HttpStatus.CREATED);
    }

    @PostMapping("/return/{borrowRecordId}")
    public ResponseEntity<BorrowRecordResponseDTO> returnBook(@PathVariable(name = "borrowRecordId") Long id) {
        return ResponseEntity.ok(borrowService.returnBook(id));
    }

    @PatchMapping("/renew/{borrowRecordId}")
    public ResponseEntity<BorrowRecordResponseDTO> renewBook(@PathVariable(name = "borrowRecordId") Long id) {
        return ResponseEntity.ok(borrowService.renewBook(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BorrowRecordResponseDTO> getBorrowRecordById(@PathVariable Long id) {
        return ResponseEntity.ok(borrowService.getBorrowRecordById(id));
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<BorrowRecordResponseDTO>> getMemberBorrowHistory(@PathVariable(name = "memberId") Long id) {
        return ResponseEntity.ok(borrowService.getMemberBorrowHistory(id));
    }

    @GetMapping("/overdue")
    public ResponseEntity<List<BorrowRecordResponseDTO>> getOverdueRecords() {
        return ResponseEntity.ok(borrowService.getOverdueRecords());
    }
}
