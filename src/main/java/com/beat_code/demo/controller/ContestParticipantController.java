package com.beat_code.demo.controller;

import com.beat_code.demo.dto.contestDTOs.ContestResponseDto;
import com.beat_code.demo.dto.contestParticipantDTOs.ContestParticipantRequestDto;
import com.beat_code.demo.dto.contestParticipantDTOs.ContestParticipantResponseDto;
import com.beat_code.demo.service.ContestParticipantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ContestParticipantController {

    private final ContestParticipantService contestParticipantService;

    @PostMapping("/api/contest-participants")
    public ResponseEntity<ContestParticipantResponseDto> addParticipantToContest(@RequestBody ContestParticipantRequestDto requestDto) {
        ContestParticipantResponseDto contestParticipant = contestParticipantService.addParticipantToContest(
            requestDto.getContestId(), requestDto.getParticipantId(), requestDto.getParticipantRole()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(contestParticipant);
    }

    @GetMapping("/api/contests/{contestId}/participants")
    public ResponseEntity<List<ContestParticipantResponseDto>> getContestParticipants(@PathVariable Long contestId) {
        List<ContestParticipantResponseDto> participants = contestParticipantService.getContestParticipants(contestId);
        return ResponseEntity.ok(participants);
    }

    @GetMapping("/api/users/{userId}/contests")
    public ResponseEntity<List<ContestResponseDto>> getAllContestsOfUser(@PathVariable Long userId) {
        List<ContestResponseDto> contests = contestParticipantService.getAllContestsOfUser(userId);
        return ResponseEntity.ok(contests);
    }

    @PatchMapping("/api/contest-participants/{id}")
    public ResponseEntity<ContestParticipantResponseDto> updateParticipantRole(@PathVariable Long id,@RequestBody ContestParticipantRequestDto requestDto) {
        ContestParticipantResponseDto updatedParticipant = contestParticipantService.updateParticipantRoleById(
            id, requestDto.getParticipantRole());
        return ResponseEntity.ok(updatedParticipant);
    }

    @DeleteMapping("/api/contest-participants/{id}")
    public ResponseEntity<Void> removeParticipantFromContest(@PathVariable Long id) {
        contestParticipantService.removeParticipantById(id);
        return ResponseEntity.noContent().build();
    }
}
