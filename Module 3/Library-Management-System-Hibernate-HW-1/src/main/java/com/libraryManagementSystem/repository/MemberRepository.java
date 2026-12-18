package com.libraryManagementSystem.repository;

import com.libraryManagementSystem.entity.MemberEntity;
import com.libraryManagementSystem.entity.type.MemberStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<MemberEntity, Long> {
    Optional<MemberEntity> findByMembershipCode(String membershipCode);
    Optional<MemberEntity> findByEmailIgnoreCase(String email);
    boolean existsByEmailIgnoreCase(String email);
    boolean existsByPhone(String phone);
    List<MemberEntity> findByFullNameContainingIgnoreCase(String name);
    List<MemberEntity> findByStatus(MemberStatus status);
    List<MemberEntity> findByExpiryDateBeforeAndStatus(LocalDate date, MemberStatus status);
}
