package com.libraryManagementSystem.repository;

import com.libraryManagementSystem.entity.BorrowRecordEntity;
import com.libraryManagementSystem.entity.type.BorrowStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface BorrowRepository extends JpaRepository<BorrowRecordEntity, Long> {

    @Query("select br from BorrowRecordEntity br join fetch br.book join fetch br.member left join fetch br.fine where br.id = :id")
    Optional<BorrowRecordEntity> findByIdWithDetails(@Param("id") Long id);

    @Query("select br from BorrowRecordEntity br join fetch br.book join fetch br.member left join fetch br.fine where br.member.id = :memberId order by br.issueDate desc")
    List<BorrowRecordEntity> findByMemberIdWithDetails(@Param("memberId") Long memberId);

    long countByMemberIdAndStatus(Long memberId, BorrowStatus status);
    boolean existsByMemberIdAndBookIdAndStatus(Long memberId, Long bookId, BorrowStatus status);

    @Query("select br from BorrowRecordEntity br join fetch br.book join fetch br.member where br.status='ISSUED' and br.dueDate < :today")
    List<BorrowRecordEntity> findOverDueRecords(@Param("today") LocalDate today);
}
