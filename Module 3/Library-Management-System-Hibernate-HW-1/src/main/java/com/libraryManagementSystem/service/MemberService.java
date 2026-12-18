package com.libraryManagementSystem.service;

import com.libraryManagementSystem.dto.request.MemberRequestDTO;
import com.libraryManagementSystem.dto.response.MemberResponseDTO;

import java.util.List;

public interface MemberService {
    MemberResponseDTO registerMember(MemberRequestDTO memberRequestDTO);
    List<MemberResponseDTO> getAllMembers();
    MemberResponseDTO getMemberById(Long id);
    MemberResponseDTO getMemberByCode(String membershipCode);
    MemberResponseDTO updateMember(Long id, MemberRequestDTO memberRequestDTO);
    MemberResponseDTO updateMemberStatus(Long id, String status);
    void deleteMember(Long id);
}
