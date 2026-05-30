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
@RequiredArgsConstructor
public class ContestInvitationController {

    private final ContestInvitationService contestInvitationService;

    @PostMapping("/api/contest-invitations")
    public ResponseEntity<ContestInvitationResponseDto> sendInvitation(@RequestBody ContestInvitationRequestDto requestDto) {
        ContestInvitationResponseDto invitation = contestInvitationService.sendInvitation(
            requestDto.getContestId(),
            requestDto.getUserId(),
            requestDto.getInvitedById()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(invitation);
    }

    @GetMapping("/api/contests/{contestId}/invitations")
    public ResponseEntity<List<ContestInvitationResponseDto>> getContestInvitations(@PathVariable Long contestId) {
        List<ContestInvitationResponseDto> invitations = contestInvitationService.getContestInvitations(contestId);
        return ResponseEntity.ok(invitations);
    }

    @GetMapping("/api/users/{userId}/invitations")
    public ResponseEntity<List<ContestInvitationResponseDto>> getUserInvitations(@PathVariable Long userId) {
        List<ContestInvitationResponseDto> invitations = contestInvitationService.getUserInvitations(userId);
        return ResponseEntity.ok(invitations);
    }

    @PatchMapping("/api/contest-invitations/{id}")
    public ResponseEntity<ContestInvitationResponseDto> updateInvitationStatus(@PathVariable Long id, @RequestBody ContestInvitationRequestDto requestDto) {
        ContestInvitationResponseDto updatedInvitation = contestInvitationService.updateInvitationStatus(id, requestDto.getInvitationStatus());
        return ResponseEntity.ok(updatedInvitation);
    }

    @DeleteMapping("/api/contest-invitations/{id}")
    public ResponseEntity<Void> cancelInvitation(@PathVariable Long id) {
        contestInvitationService.cancelInvitation(id);
        return ResponseEntity.noContent().build();
    }
}
