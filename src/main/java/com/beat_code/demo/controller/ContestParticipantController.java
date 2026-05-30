package com.beat_code.demo.controller;

import com.beat_code.demo.dto.contestParticipantDTOs.ContestParticipantRequestDto;
import com.beat_code.demo.dto.contestParticipantDTOs.ContestParticipantResponseDto;

import com.beat_code.demo.dto.contestParticipantDTOs.ContestParticipantRoleChangeRequestDto;
import com.beat_code.demo.service.ContestParticipantService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/contest-participants")
public class ContestParticipantController {

    private final ContestParticipantService contestParticipantService;

    @PostMapping
    public ResponseEntity<ContestParticipantResponseDto> addParticipantToContest(
            @RequestBody ContestParticipantRequestDto requestDto
    ) {
        ContestParticipantResponseDto contestParticipant =
                contestParticipantService.addParticipantToContest(
                        requestDto
                );
        return ResponseEntity.status(HttpStatus.CREATED).body(contestParticipant);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ContestParticipantResponseDto> updateParticipantRole(
            @PathVariable Long id,
            @RequestBody ContestParticipantRoleChangeRequestDto requestDto) {
        ContestParticipantResponseDto updatedParticipant =
                contestParticipantService.updateParticipantRoleById(
                        id, requestDto
                );
        return ResponseEntity.ok(updatedParticipant);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeParticipantFromContest(@PathVariable Long id) {
        contestParticipantService.removeParticipantById(id);
        return ResponseEntity.noContent().build();
    }

}
