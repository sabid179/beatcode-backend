package com.beat_code.demo.controller;

import com.beat_code.demo.dto.collaboratorDTOs.CollaboratorResponseDto;
import com.beat_code.demo.dto.contestClarificationDTOs.ContestClarificationResponseDto;
import com.beat_code.demo.dto.contestDTOs.ContestRequestDto;
import com.beat_code.demo.dto.contestDTOs.ContestResponseDto;
import com.beat_code.demo.dto.contestInvitationDTOs.ContestInvitationResponseDto;
import com.beat_code.demo.dto.contestParticipantDTOs.ContestParticipantResponseDto;

import com.beat_code.demo.dto.massAccountCreationRequestDTOs.MassAccountCreationRequestRequestDto;
import com.beat_code.demo.dto.massAccountCreationRequestDTOs.MassAccountCreationRequestResponseDto;
import com.beat_code.demo.model.MassAccountCreationRequest;
import com.beat_code.demo.service.*;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contests")
@RequiredArgsConstructor
public class ContestController {
    
    private final ContestService contestService;
    private final CollaboratorService collaboratorService;
    private final ContestClarificationService contestClarificationService;
    private final ContestParticipantService contestParticipantService;
    private final ContestInvitationService contestInvitationService;
    private final MassAccountCreationRequestService massAccountCreationRequestService;
    
    @GetMapping
    public ResponseEntity<List<ContestResponseDto>> getAllContests() {
        List<ContestResponseDto> contests = contestService.getAllContests();
        return ResponseEntity.ok(contests);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ContestResponseDto> getContestById(@PathVariable Long id) {
        ContestResponseDto contest = contestService.getContestById(id);
        return ResponseEntity.ok(contest);
    }
    
    @PostMapping
    public ResponseEntity<ContestResponseDto> createContest(@RequestBody ContestRequestDto contestRequestDto) {
        ContestResponseDto createdContest = contestService.createContest(contestRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdContest);
    }
    
    @PatchMapping("/{id}")
    public ResponseEntity<ContestResponseDto> updateContest(
            @PathVariable Long id,
            @RequestBody ContestRequestDto contestRequestDto) {
        ContestResponseDto updatedContest = contestService.updateContest(id, contestRequestDto);
        return ResponseEntity.ok(updatedContest);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContest(@PathVariable Long id) {
        contestService.deleteContest(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/collaborators")
    public ResponseEntity<List<CollaboratorResponseDto>> getContestCollaborators(
            @PathVariable Long id
    ) {
        List<CollaboratorResponseDto> collaborators =
                collaboratorService.contestCollaborators(id);
        return ResponseEntity.ok(collaborators);
    }

    @GetMapping("/{id}/clarifications")
    public ResponseEntity<List<ContestClarificationResponseDto>> getAllClarificationsOfAContest(
            @PathVariable Long id
    ) {
        List<ContestClarificationResponseDto> clarifications =
                contestClarificationService.getAllClarificationsOfAContest(id);
        return ResponseEntity.ok(clarifications);
    }

    @GetMapping("/{id}/participants")
    public ResponseEntity<List<ContestParticipantResponseDto>> getContestParticipants(
            @PathVariable Long id
    ) {
        List<ContestParticipantResponseDto> participants =
                contestParticipantService.getContestParticipants(id);
        return ResponseEntity.ok(participants);
    }

    @GetMapping("{id}/invitations")
    public ResponseEntity<List<ContestInvitationResponseDto>> getContestInvitations(
            @PathVariable Long id
    ) {
        List<ContestInvitationResponseDto> invitations =
                contestInvitationService.getContestInvitations(id);
        return ResponseEntity.ok(invitations);
    }

    @GetMapping("/{contestId}/mass-account-creation-request")
    public ResponseEntity<MassAccountCreationRequestResponseDto> getMassAccountCreationRequestForAContest(
            @PathVariable Long contestId
    ) {
        return ResponseEntity.ok(
                massAccountCreationRequestService.requestForAContest(contestId)
        );
    }

}
