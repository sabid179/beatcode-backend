package com.beat_code.demo.controller;

import com.beat_code.demo.dto.contestClarificationDTOs.ContestClarificationAskRequestDto;
import com.beat_code.demo.dto.contestClarificationDTOs.ContestClarificationReplyRequestDto;
import com.beat_code.demo.dto.contestClarificationDTOs.ContestClarificationResponseDto;

import com.beat_code.demo.service.ContestClarificationService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contest-clarifications")
@RequiredArgsConstructor
public class ContestClarificationController {

    private final ContestClarificationService contestClarificationService;

    @PostMapping
    public ResponseEntity<ContestClarificationResponseDto> askForClarification(
            @RequestBody ContestClarificationAskRequestDto contestClarificationAskRequestDto
    ) {
        ContestClarificationResponseDto responseDto =
                contestClarificationService.askForClarification(contestClarificationAskRequestDto);
        return ResponseEntity.ok(responseDto);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ContestClarificationResponseDto> clarifyContestantQuery (
            @PathVariable Long id,
            @RequestBody ContestClarificationReplyRequestDto replyRequestDto
            ) {
        ContestClarificationResponseDto responseDto =
                contestClarificationService.clarifyContestantQuery(id, replyRequestDto);
        return ResponseEntity.ok(responseDto);
    }

}
