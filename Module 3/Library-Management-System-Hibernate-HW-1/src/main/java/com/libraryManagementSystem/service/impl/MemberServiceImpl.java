package com.libraryManagementSystem.service.impl;

import com.libraryManagementSystem.dto.request.MemberRequestDTO;
import com.libraryManagementSystem.dto.response.MemberResponseDTO;
import com.libraryManagementSystem.entity.MemberEntity;
import com.libraryManagementSystem.entity.type.MemberStatus;
import com.libraryManagementSystem.entity.type.MembershipType;
import com.libraryManagementSystem.exception.ConflictException;
import com.libraryManagementSystem.exception.ResourceNotFoundException;
import com.libraryManagementSystem.repository.MemberRepository;
import com.libraryManagementSystem.service.MemberService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Year;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {
    private final MemberRepository memberRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public MemberResponseDTO registerMember(MemberRequestDTO memberRequestDTO) {
        String normalizedEmail = memberRequestDTO.getEmail().trim().toLowerCase();
        String cleanPhone = memberRequestDTO.getPhone().trim();

        if (memberRepository.existsByEmailIgnoreCase(normalizedEmail))
            throw new ConflictException("Member already registered with email: " + normalizedEmail);

        if (memberRepository.existsByPhone(cleanPhone))
            throw new ConflictException("Member already registered with phone: " + cleanPhone);

        MembershipType type = MembershipType.valueOf(memberRequestDTO.getMembershipType().toUpperCase());

        MemberEntity memberEntity = modelMapper.map(memberRequestDTO, MemberEntity.class);
        memberEntity.setId(null);
        memberEntity.setEmail(normalizedEmail);
        memberEntity.setPhone(cleanPhone);;
        memberEntity.setMembershipType(type);
        memberEntity.setStatus(MemberStatus.ACTIVE);
        memberEntity.setJoinedDate(LocalDate.now());
        memberEntity.setExpiryDate(
                memberRequestDTO.getExpiryDate() != null
                ? memberRequestDTO.getExpiryDate()
                : LocalDate.now().plusYears(1)
        );
        memberEntity.setMaxBookAllowed(resolveMaxBooks(type));
        memberEntity.setMembershipCode("LIB-" + Year.now().getValue() + "-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase());

        return modelMapper.map(memberRepository.save(memberEntity), MemberResponseDTO.class);
    }

    @Override
    public List<MemberResponseDTO> getAllMembers() {
        return memberRepository.findAll()
                .stream()
                .map(memberEntity -> modelMapper.map(memberEntity, MemberResponseDTO.class))
                .toList();
    }

    @Override
    public MemberResponseDTO getMemberById(Long id) {
        MemberEntity memberEntity = memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with id: " + id));
        return modelMapper.map(memberEntity, MemberResponseDTO.class);
    }

    @Override
    public MemberResponseDTO getMemberByCode(String membershipCode) {
        MemberEntity memberEntity = memberRepository.findByMembershipCode(membershipCode.trim().toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with code: " + membershipCode));
        return modelMapper.map(memberEntity, MemberResponseDTO.class);
    }

    @Override
    @Transactional
    public MemberResponseDTO updateMember(Long id, MemberRequestDTO memberRequestDTO) {
        MemberEntity existingMember = memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with id: " + id));

        String normalizedEmail = memberRequestDTO.getEmail().trim().toLowerCase();
        String cleanPhone = memberRequestDTO.getPhone().trim();

        if (!existingMember.getEmail().equalsIgnoreCase(normalizedEmail)
            && memberRepository.existsByEmailIgnoreCase(normalizedEmail))
            throw new ConflictException("Email already in use by another member: " + normalizedEmail);

        if (!existingMember.getPhone().equalsIgnoreCase(cleanPhone)
            && memberRepository.existsByPhone(cleanPhone))
            throw new ConflictException("Phone already in use by another member: " + cleanPhone);

        MembershipType membershipType = MembershipType.valueOf(memberRequestDTO.getMembershipType().trim().toUpperCase());
        modelMapper.map(memberRequestDTO, existingMember);
        existingMember.setId(id);
        existingMember.setEmail(normalizedEmail);
        existingMember.setPhone(cleanPhone);
        existingMember.setMembershipType(membershipType);
        existingMember.setMaxBookAllowed(resolveMaxBooks(membershipType));

        return modelMapper.map(memberRepository.save(existingMember), MemberResponseDTO.class);
    }

    @Override
    @Transactional
    public MemberResponseDTO updateMemberStatus(Long id, String status) {
        MemberEntity existingMember = memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with id: " + id));

        existingMember.setStatus(MemberStatus.valueOf(status.trim().toUpperCase()));
        return modelMapper.map(memberRepository.save(existingMember), MemberResponseDTO.class);
    }

    @Override
    public void deleteMember(Long id) {
        MemberEntity existingMember = memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with id: " + id));
        memberRepository.delete(existingMember);
    }

    private int resolveMaxBooks(MembershipType type) {
        return switch (type) {
            case PUBLIC -> 2;
            case FACULTY -> 5;
            case STUDENT -> 3;
        };
    }
}
