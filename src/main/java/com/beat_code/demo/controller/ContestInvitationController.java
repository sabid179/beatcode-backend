package com.beat_code.demo.controller;

import com.beat_code.demo.dto.contestInvitationDTOs.ContestInvitationRequestDto;
import com.beat_code.demo.dto.contestInvitationDTOs.ContestInvitationResponseDto;
import com.beat_code.demo.dto.contestInvitationDTOs.ContestInvitationUpdateStatusRequestDto;

import com.beat_code.demo.service.ContestInvitationService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/contest-invitations")
public class ContestInvitationController {

    private final ContestInvitationService contestInvitationService;

    @PostMapping
    public ResponseEntity<ContestInvitationResponseDto> sendInvitation(
            @RequestBody ContestInvitationRequestDto requestDto
    ) {
        ContestInvitationResponseDto invitation = contestInvitationService.sendInvitation(
            requestDto
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(invitation);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ContestInvitationResponseDto> updateInvitationStatus(
            @PathVariable Long id,
            @RequestBody ContestInvitationUpdateStatusRequestDto requestDto
    ) {
        ContestInvitationResponseDto updatedInvitation =
                contestInvitationService.updateInvitationStatus(
                        id,
                        requestDto
                );
        return ResponseEntity.ok(updatedInvitation);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelInvitation(@PathVariable Long id) {
        contestInvitationService.cancelInvitation(id);
        return ResponseEntity.noContent().build();
    }

}
