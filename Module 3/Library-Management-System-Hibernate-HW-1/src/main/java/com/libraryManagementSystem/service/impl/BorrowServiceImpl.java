package com.libraryManagementSystem.service.impl;

import com.libraryManagementSystem.dto.request.BorrowRequestDTO;
import com.libraryManagementSystem.dto.response.BorrowRecordResponseDTO;
import com.libraryManagementSystem.entity.BookEntity;
import com.libraryManagementSystem.entity.BorrowRecordEntity;
import com.libraryManagementSystem.entity.FineEntity;
import com.libraryManagementSystem.entity.MemberEntity;
import com.libraryManagementSystem.entity.type.BorrowStatus;
import com.libraryManagementSystem.entity.type.FineStatus;
import com.libraryManagementSystem.entity.type.MemberStatus;
import com.libraryManagementSystem.exception.ResourceNotFoundException;
import com.libraryManagementSystem.repository.BookRepository;
import com.libraryManagementSystem.repository.BorrowRepository;
import com.libraryManagementSystem.repository.FineRepository;
import com.libraryManagementSystem.repository.MemberRepository;
import com.libraryManagementSystem.service.BorrowService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BorrowServiceImpl implements BorrowService {
    private final BorrowRepository borrowRepository;
    private final ModelMapper modelMapper;
    private final FineRepository fineRepository;
    private final MemberRepository memberRepository;
    private final BookRepository bookRepository;

    private static final int DEFAULT_LOAD_DAYS = 14;
    private static final int RENEWAL_EXTENSION_DAYS = 7;
    private static final int MAX_RENEWALS = 2;
    private static final BigDecimal DAILY_FINE_RATE = BigDecimal.valueOf(10);
    private static final BigDecimal MAX_UNPAID_FINE_LIMIT = BigDecimal.valueOf(100);

    @Override
    @Transactional
    public BorrowRecordResponseDTO issueBook(BorrowRequestDTO borrowRequestDTO) {
        MemberEntity existingMember = memberRepository.findById(borrowRequestDTO.getBookId())
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with id: " + borrowRequestDTO.getMemberId()));

        if (existingMember.getStatus() != MemberStatus.ACTIVE || existingMember.getExpiryDate().isBefore(LocalDate.now()))
            throw new IllegalArgumentException("Member account is not active or membership has expire.");

        BigDecimal unpaidFines = fineRepository.calculateTotalUnpaidFinesByMember(existingMember.getId());
        if (unpaidFines.compareTo(MAX_UNPAID_FINE_LIMIT) > 0)
            throw new IllegalArgumentException("Cannot issue book. Member has unpaid fines total fine ₹" + unpaidFines);

        long activeBorrows = borrowRepository.countByMemberIdAndStatus(existingMember.getId(), BorrowStatus.ISSUED);
        if (activeBorrows >= existingMember.getMaxBookAllowed())
            throw new IllegalArgumentException("Member has reached maximum borrow limit of " + existingMember.getMaxBookAllowed() + " books.");

        BookEntity bookEntity = bookRepository.findById(borrowRequestDTO.getBookId())
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + borrowRequestDTO.getBookId()));
        if (bookEntity.getTotalCopies() <= 0)
            throw new IllegalArgumentException("No copies currently available for book: " + bookEntity.getTitle());

        if (borrowRepository.existsByMemberIdAndBookIdAndStatus(existingMember.getId(), bookEntity.getId(), BorrowStatus.ISSUED))
            throw new IllegalArgumentException("Member already has an active copy of this book issued.");

        bookEntity.setAvailableCopies(bookEntity.getTotalCopies() - 1);
        bookRepository.save(bookEntity);

        BorrowRecordEntity borrowRecordEntity = BorrowRecordEntity.builder()
                .book(bookEntity)
                .member(existingMember)
                .issueDate(LocalDate.now())
                .dueDate(LocalDate.now().plusDays(DEFAULT_LOAD_DAYS))
                .renewalCount(0)
                .status(BorrowStatus.ISSUED)
                .build();

        return modelMapper.map(borrowRepository.save(borrowRecordEntity), BorrowRecordResponseDTO.class);
    }

    @Override
    @Transactional
    public BorrowRecordResponseDTO returnBook(Long borrowRecordId) {
        BorrowRecordEntity record = borrowRepository.findByIdWithDetails(borrowRecordId)
                .orElseThrow(() -> new ResourceNotFoundException("Borrow record not found with id: " + borrowRecordId));

        if (record.getStatus() == BorrowStatus.RETURNED)
            throw new IllegalArgumentException("This book has already been returned.");

        LocalDate today = LocalDate.now();
        record.setReturnDate(today);
        record.setStatus(BorrowStatus.RETURNED);

        BookEntity book = record.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        if (today.isAfter(record.getDueDate())) {
            int overDueDays = (int) ChronoUnit.DAYS.between(record.getDueDate(), today);
            BigDecimal fineAmount = DAILY_FINE_RATE.multiply(BigDecimal.valueOf(overDueDays));

            FineEntity fine = FineEntity.builder()
                    .borrowRecord(record)
                    .overdueDays(overDueDays)
                    .amount(fineAmount)
                    .paidStatus(FineStatus.UNPAID)
                    .remarks("Overdue by " + overDueDays + " day(s).")
                    .build();

            fineRepository.save(fine);
            record.setFine(fine);
        }

        return modelMapper.map(borrowRepository.save(record), BorrowRecordResponseDTO.class);
    }

    @Override
    @Transactional
    public BorrowRecordResponseDTO renewBook(Long borrowRecordId) {
        BorrowRecordEntity record = borrowRepository.findByIdWithDetails(borrowRecordId)
                .orElseThrow(() -> new ResourceNotFoundException("Borrow record not found with id: " + borrowRecordId));

        if (record.getStatus() != BorrowStatus.ISSUED)
            throw new IllegalArgumentException("Only currently issued books can be renewed.");

        if (LocalDate.now().isAfter(record.getDueDate()))
            throw new IllegalArgumentException("Overdue books cannot be renewed. Please return the book first.");

        if (record.getRenewalCount() >= MAX_RENEWALS)
            throw new IllegalArgumentException("Maximum renewal limit (" + MAX_RENEWALS + ") reached.");

        record.setDueDate(record.getDueDate().plusDays(RENEWAL_EXTENSION_DAYS));
        record.setRenewalCount(record.getRenewalCount() + 1);

        return modelMapper.map(borrowRepository.save(record), BorrowRecordResponseDTO.class);
    }

    @Override
    public BorrowRecordResponseDTO getBorrowRecordById(Long id) {
        BorrowRecordEntity record = borrowRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new ResourceNotFoundException("Borrow record not found with id: " + id));
        return modelMapper.map(record, BorrowRecordResponseDTO.class);
    }

    @Override
    public List<BorrowRecordResponseDTO> getMemberBorrowHistory(Long memberId) {
        if (!memberRepository.existsById(memberId))
            throw new ResourceNotFoundException("Member not found with id: " + memberId);
        return borrowRepository.findByMemberIdWithDetails(memberId)
                .stream()
                .map(borrowRecordEntity -> modelMapper.map(borrowRecordEntity, BorrowRecordResponseDTO.class))
                .toList();
    }

    @Override
    public List<BorrowRecordResponseDTO> getOverdueRecords() {
        return borrowRepository.findOverDueRecords(LocalDate.now())
                .stream()
                .map(borrowRecordEntity -> modelMapper.map(borrowRecordEntity, BorrowRecordResponseDTO.class))
                .toList();
    }
}
