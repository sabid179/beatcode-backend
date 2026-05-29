package com.beat_code.demo.controller;

import com.beat_code.demo.dto.contestApprovalRequestDTOs.ContestApprovalRequestRequestDto;
import com.beat_code.demo.dto.contestApprovalRequestDTOs.ContestApprovalRequestResponseDto;
import com.beat_code.demo.dto.contestApprovalRequestDTOs.ContestApprovalRequestStatusUpdateRequestDto;
import com.beat_code.demo.service.ContestApprovalRequestService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contest-approval-requests")
public class ContestApprovalRequestController {

    private final ContestApprovalRequestService contestApprovalRequestService;

    public ContestApprovalRequestController(ContestApprovalRequestService contestApprovalRequestService) {
        this.contestApprovalRequestService = contestApprovalRequestService;
    }

    @GetMapping
    public ResponseEntity<List<ContestApprovalRequestResponseDto>> getAllContestApprovalRequests() {
        List<ContestApprovalRequestResponseDto> responseDto =
                contestApprovalRequestService.getAllContestApprovalRequests();
        return ResponseEntity.ok(responseDto);
    }

    @PostMapping
    public ResponseEntity<ContestApprovalRequestResponseDto> submitContestApprovalRequest(
            @RequestBody ContestApprovalRequestRequestDto contestApprovalRequestRequestDto
    ) {
        ContestApprovalRequestResponseDto submittedRequest =
                contestApprovalRequestService.submitContestApprovalRequest(
                        contestApprovalRequestRequestDto
                );
        return ResponseEntity.status(HttpStatus.CREATED).body(submittedRequest);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContestApprovalRequestResponseDto> getContestApprovalRequest(
            @PathVariable Long id
    ) {
        ContestApprovalRequestResponseDto responseDto =
                contestApprovalRequestService.getContestApprovalRequest(id);
        return ResponseEntity.ok(responseDto);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ContestApprovalRequestResponseDto> updateContestApprovalRequestStatus(
            @PathVariable Long id,
            @RequestBody ContestApprovalRequestStatusUpdateRequestDto contestApprovalRequestStatusUpdateRequestDto
    ) {
        ContestApprovalRequestResponseDto responseDto =
                contestApprovalRequestService.updateContestApprovalRequestStatus(
                        id, contestApprovalRequestStatusUpdateRequestDto
                );
        return ResponseEntity.ok(responseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContestApprovalRequest(
            @PathVariable Long id
    ) {
        contestApprovalRequestService.deleteContestApprovalRequest(id);
        return ResponseEntity.noContent().build();
    }

}
