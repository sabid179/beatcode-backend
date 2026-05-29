package com.beat_code.demo.service;

import com.beat_code.demo.dto.contestApprovalRequestDTOs.ContestApprovalRequestRequestDto;
import com.beat_code.demo.dto.contestApprovalRequestDTOs.ContestApprovalRequestResponseDto;
import com.beat_code.demo.dto.contestApprovalRequestDTOs.ContestApprovalRequestStatusUpdateRequestDto;

import java.util.List;

public interface ContestApprovalRequestService {
    List<ContestApprovalRequestResponseDto> getAllContestApprovalRequests();

    ContestApprovalRequestResponseDto submitContestApprovalRequest(
            ContestApprovalRequestRequestDto contestApprovalRequestRequestDto
    );

    ContestApprovalRequestResponseDto getContestApprovalRequest (
            Long id
    );

    ContestApprovalRequestResponseDto updateContestApprovalRequestStatus(
            Long id,
            ContestApprovalRequestStatusUpdateRequestDto contestApprovalRequestStatusUpdateRequestDto
    );

    void deleteContestApprovalRequest(Long id);

}
