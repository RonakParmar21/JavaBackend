package com.libraryManagementSystem.service;

import com.libraryManagementSystem.dto.request.BorrowRequestDTO;
import com.libraryManagementSystem.dto.response.BorrowRecordResponseDTO;

import java.util.List;

public interface BorrowService {
    BorrowRecordResponseDTO issueBook(BorrowRequestDTO borrowRequestDTO);
    BorrowRecordResponseDTO returnBook(Long borrowRecordId);
    BorrowRecordResponseDTO renewBook(Long borrowRecordId);
    BorrowRecordResponseDTO getBorrowRecordById(Long id);
    List<BorrowRecordResponseDTO> getMemberBorrowHistory(Long memberId);
    List<BorrowRecordResponseDTO> getOverdueRecords();
}
