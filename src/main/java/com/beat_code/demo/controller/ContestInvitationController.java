package com.beat_code.demo.controller;

import com.beat_code.demo.dto.contestInvitationDTOs.ContestInvitationRequestDto;
import com.beat_code.demo.dto.contestInvitationDTOs.ContestInvitationResponseDto;
import com.beat_code.demo.service.ContestInvitationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invitations")
@RequiredArgsConstructor
public class ContestInvitationController {

    private final ContestInvitationService contestInvitationService;

    @PostMapping
    public ResponseEntity<ContestInvitationResponseDto> sendInvitation(@RequestBody ContestInvitationRequestDto requestDto) {
        ContestInvitationResponseDto invitation = contestInvitationService.sendInvitation(
            requestDto.getContestId(),
            requestDto.getUserId(),
            requestDto.getInvitedById()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(invitation);
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<List<ContestInvitationResponseDto>> getUserInvitations(@PathVariable Long userId) {
        List<ContestInvitationResponseDto> invitations = contestInvitationService.getUserInvitations(userId);
        return ResponseEntity.ok(invitations);
    }

    @PatchMapping("/{invitationId}")
    public ResponseEntity<ContestInvitationResponseDto> updateInvitationStatus(@PathVariable Long invitationId,@RequestBody ContestInvitationRequestDto requestDto) {
        ContestInvitationResponseDto updatedInvitation = contestInvitationService.updateInvitationStatus(invitationId,requestDto.getInvitationStatus());
        return ResponseEntity.ok(updatedInvitation);
    }
}
