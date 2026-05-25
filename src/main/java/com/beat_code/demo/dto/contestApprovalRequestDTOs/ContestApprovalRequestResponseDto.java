package com.beat_code.demo.dto.contestApprovalRequestDTOs;

import com.beat_code.demo.dto.contestDTOs.ContestResponseDto;

import com.beat_code.demo.model.ContestApprovalRequest;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ContestApprovalRequestResponseDto {

    private Long id;

    private ContestResponseDto contest;

    private String requestLetter;

    private LocalDateTime createdAt;

    public static ContestApprovalRequestResponseDto fromContestApprovalRequest(ContestApprovalRequest contestApprovalRequest) {
        ContestApprovalRequestResponseDto responseDto = new ContestApprovalRequestResponseDto();
        responseDto.id = contestApprovalRequest.getId();
        responseDto.contest = contestApprovalRequest.getContest() != null?
                ContestResponseDto.fromContest(contestApprovalRequest.getContest())
        : null;
        responseDto.requestLetter = contestApprovalRequest.getRequestLetter();
        responseDto.createdAt = contestApprovalRequest.getCreatedAt();
        return responseDto;
    }

}
