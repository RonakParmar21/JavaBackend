package com.libraryManagementSystem.controller;

import com.libraryManagementSystem.dto.request.MemberRequestDTO;
import com.libraryManagementSystem.dto.response.MemberResponseDTO;
import com.libraryManagementSystem.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/members")
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;

    @PostMapping
    public ResponseEntity<MemberResponseDTO> registerMember(@Valid @RequestBody MemberRequestDTO memberRequestDTO) {
        return new ResponseEntity<>(memberService.registerMember(memberRequestDTO), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<MemberResponseDTO>> getAllMember() {
        return ResponseEntity.ok(memberService.getAllMembers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MemberResponseDTO> getMemberById(@PathVariable Long id) {
        return ResponseEntity.ok(memberService.getMemberById(id));
    }

    @GetMapping("/code/{membershipCode}")
    public ResponseEntity<MemberResponseDTO> getMemberByCode(@PathVariable(name = "membershipCode") String code) {
        return ResponseEntity.ok(memberService.getMemberByCode(code));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MemberResponseDTO> updateMember(
            @PathVariable Long id,
            @Valid @RequestBody MemberRequestDTO memberRequestDTO
    ) {
        return ResponseEntity.ok(memberService.updateMember(id, memberRequestDTO));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<MemberResponseDTO> updateMemberStatus(
            @PathVariable Long id,
            @RequestParam String status
    ) {
        return ResponseEntity.ok(memberService.updateMemberStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMember(@PathVariable Long id) {
        memberService.deleteMember(id);
        return ResponseEntity.noContent().build();
    }
}
