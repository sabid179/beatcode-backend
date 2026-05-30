package com.beat_code.demo.controller;

import com.beat_code.demo.dto.submissionDTOs.SubmissionRequestDto;
import com.beat_code.demo.dto.submissionDTOs.SubmissionResponseDto;

import com.beat_code.demo.service.SubmissionService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService submissionService;

    @GetMapping
    public ResponseEntity<List<SubmissionResponseDto>> getAllSubmissions() {
        return ResponseEntity.ok(submissionService.getAllSubmissions());
    }

    @PostMapping
    public ResponseEntity<SubmissionResponseDto> submitSolution(
            @RequestBody SubmissionRequestDto submissionRequestDto
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(submissionService.createSubmission(submissionRequestDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubmissionResponseDto> getSubmissionDetails(@PathVariable Long id) {
        return ResponseEntity.ok(submissionService.getSubmission(id));
    }
}
