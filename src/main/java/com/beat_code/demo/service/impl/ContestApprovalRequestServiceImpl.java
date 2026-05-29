package com.beat_code.demo.service.impl;

import com.beat_code.demo.dto.contestApprovalRequestDTOs.ContestApprovalRequestRequestDto;
import com.beat_code.demo.dto.contestApprovalRequestDTOs.ContestApprovalRequestResponseDto;
import com.beat_code.demo.dto.contestApprovalRequestDTOs.ContestApprovalRequestUpdateStatusRequestDto;

import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ContestApprovalRequestNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ContestNotFoundException;
import com.beat_code.demo.model.Contest;
import com.beat_code.demo.model.ContestApprovalRequest;

import com.beat_code.demo.model.enums.HostingStatus;
import com.beat_code.demo.repository.ContestApprovalRequestRepository;
import com.beat_code.demo.repository.ContestRepository;

import com.beat_code.demo.service.ContestApprovalRequestService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContestApprovalRequestServiceImpl implements ContestApprovalRequestService {

    private final ContestApprovalRequestRepository contestApprovalRequestRepository;
    private final ContestRepository contestRepository;

    @Override
    public List<ContestApprovalRequestResponseDto> getAllContestApprovalRequests() {
        List<ContestApprovalRequest> allContestApprovalRequests =
                contestApprovalRequestRepository.findAll();

        return allContestApprovalRequests
                .stream()
                .map(ContestApprovalRequestResponseDto::fromContestApprovalRequest)
                .toList();
    }

    @Override
    public ContestApprovalRequestResponseDto submitContestApprovalRequest(ContestApprovalRequestRequestDto contestApprovalRequestRequestDto) {
        Contest contest = contestRepository.findById(
                contestApprovalRequestRequestDto.getContestId()
        ).orElseThrow(() -> new ContestNotFoundException(
                contestApprovalRequestRequestDto.getContestId()
        ));

        ContestApprovalRequest contestApprovalRequest = new ContestApprovalRequest();
        contestApprovalRequest.setContest(contest);
        contestApprovalRequest.setRequestLetter(
                contestApprovalRequestRequestDto.getRequestLetter()
        );

        contest.setHostingStatus(HostingStatus.PENDING);

        contestRepository.save(contest);
        ContestApprovalRequest response = contestApprovalRequestRepository.save(contestApprovalRequest);

        return ContestApprovalRequestResponseDto.fromContestApprovalRequest(response);
    }

    @Override
    public ContestApprovalRequestResponseDto getContestApprovalRequest(Long id) {
        ContestApprovalRequest contestApprovalRequest =
                contestApprovalRequestRepository.findById(id)
                        .orElseThrow(
                                () -> new ContestApprovalRequestNotFoundException(id)
                        );
        return ContestApprovalRequestResponseDto.fromContestApprovalRequest(contestApprovalRequest);
    }

    @Override
    public ContestApprovalRequestResponseDto updateContestApprovalRequestStatus(Long id, ContestApprovalRequestUpdateStatusRequestDto contestApprovalRequestUpdateStatusRequestDto) {
        ContestApprovalRequest contestApprovalRequest =
                contestApprovalRequestRepository.findById(id)
                        .orElseThrow(
                                () -> new ContestApprovalRequestNotFoundException(id)
                        );
        Contest contest = contestApprovalRequest.getContest();

        if (contestApprovalRequestUpdateStatusRequestDto.getStatus() != null) {
            contest.setHostingStatus(
                    contestApprovalRequestUpdateStatusRequestDto.getStatus()
            );
        }

        return ContestApprovalRequestResponseDto.fromContestApprovalRequest(
                contestApprovalRequest
        );
    }

    @Override
    public void deleteContestApprovalRequest(Long id) {
        ContestApprovalRequest contestApprovalRequest =
                contestApprovalRequestRepository.findById(id)
                        .orElseThrow(
                                () -> new ContestApprovalRequestNotFoundException(id)
                        );
        contestApprovalRequestRepository.delete(contestApprovalRequest);
    }

}
