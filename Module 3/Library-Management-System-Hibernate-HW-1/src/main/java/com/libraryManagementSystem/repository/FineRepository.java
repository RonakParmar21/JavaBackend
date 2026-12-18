package com.libraryManagementSystem.repository;

import com.libraryManagementSystem.entity.FineEntity;
import com.libraryManagementSystem.entity.type.FineStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface FineRepository extends JpaRepository<FineEntity, Long> {

    @Query("select f from FineEntity f join fetch f.borrowRecord br join fetch br.book join fetch br.member where f.id=:id")
    Optional<FineEntity> findByIdWithDetails(@Param("id") Long id);

    @Query("select f from FineEntity f join fetch f.borrowRecord br join fetch br.book join fetch br.member where f.paidStatus = :status")
    List<FineEntity> findByPaidStatusWithDetails(@Param("status")FineStatus status);

    @Query("select f from FineEntity f join fetch f.borrowRecord br join fetch br.book join fetch br.member m where m.id=:memberId")
    List<FineEntity> findByMemberIdWithDetails(@Param("memberId") Long memberId);

//    @Query("select coalesce(sum(f.amount), 0) form FineEntity f where f.borrowRecord.member.id = :memberId and f.paidStatus='UNPAID'")
//    BigDecimal calculateTotalUnpaidFinesByMember(@Param("memberId") Long memberId);
    @Query("SELECT COALESCE(SUM(f.amount), 0) FROM FineEntity f " +
            "WHERE f.borrowRecord.member.id = :memberId AND f.paidStatus = 'UNPAID'")
    BigDecimal calculateTotalUnpaidFinesByMember(@Param("memberId") Long memberId);
}
