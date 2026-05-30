package com.beat_code.demo.service.impl;

import com.beat_code.demo.dto.contestInvitationDTOs.ContestInvitationRequestDto;
import com.beat_code.demo.dto.contestInvitationDTOs.ContestInvitationResponseDto;
import com.beat_code.demo.dto.contestInvitationDTOs.ContestInvitationUpdateStatusRequestDto;

import com.beat_code.demo.exception.customExceptions.alreadyExistsExceptions.ContestInvitationAlreadyExistsException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ContestInvitationNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ContestNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.UserNotFoundException;

import com.beat_code.demo.model.Contest;
import com.beat_code.demo.model.ContestInvitation;
import com.beat_code.demo.model.User;
import com.beat_code.demo.model.enums.InvitationStatus;

import com.beat_code.demo.repository.ContestInvitationRepository;
import com.beat_code.demo.repository.ContestRepository;
import com.beat_code.demo.repository.UserRepository;

import com.beat_code.demo.service.ContestInvitationService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContestInvitationServiceImpl implements ContestInvitationService {

    private final ContestInvitationRepository contestInvitationRepository;
    private final ContestRepository contestRepository;
    private final UserRepository userRepository;

    @Override
    public ContestInvitationResponseDto sendInvitation(ContestInvitationRequestDto requestDto) {
        Contest contest = contestRepository.findById(requestDto.getContestId())
                .orElseThrow(() -> new ContestNotFoundException(requestDto.getContestId()));
        
        User user = userRepository.findById(requestDto.getUserId())
                .orElseThrow(() -> new UserNotFoundException(requestDto.getUserId()));
        
        User invitedBy = userRepository.findById(requestDto.getInvitedById())
                .orElseThrow(() -> new UserNotFoundException(requestDto.getInvitedById()));
        
        if (contestInvitationRepository.existsByContest_IdAndUser_Id(
                requestDto.getContestId(), requestDto.getUserId())) {
            throw new ContestInvitationAlreadyExistsException(
                    requestDto.getContestId(), requestDto.getUserId());
        }
        
        ContestInvitation invitation = new ContestInvitation();
        invitation.setContest(contest);
        invitation.setUser(user);
        invitation.setInvitedBy(invitedBy);
        invitation.setInvitationStatus(InvitationStatus.PENDING);
        
        ContestInvitation sentInvitation = contestInvitationRepository.save(invitation);
        return ContestInvitationResponseDto.fromContestInvitation(sentInvitation);
    }

    @Override
    public List<ContestInvitationResponseDto> getContestInvitations(Long contestId) {
        contestRepository.findById(contestId)
                .orElseThrow(() -> new ContestNotFoundException(contestId));
        
        return contestInvitationRepository.findByContest_Id(contestId)
                .stream()
                .map(ContestInvitationResponseDto::fromContestInvitation)
                .toList();
    }

    @Override
    public List<ContestInvitationResponseDto> getUserInvitations(Long userId) {
        userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        
        return contestInvitationRepository.findByUser_Id(userId)
                .stream()
                .map(ContestInvitationResponseDto::fromContestInvitation)
                .toList();
    }

    @Override
    public ContestInvitationResponseDto updateInvitationStatus(
            Long invitationId,
            ContestInvitationUpdateStatusRequestDto requestDto
    ) {
        ContestInvitation invitation = contestInvitationRepository.findById(invitationId)
                .orElseThrow(() -> new ContestInvitationNotFoundException(invitationId));

        if (requestDto.getInvitationStatus() != null) {
            invitation.setInvitationStatus(requestDto.getInvitationStatus());
        }

        ContestInvitation updatedInvitation = contestInvitationRepository.save(invitation);
        return ContestInvitationResponseDto.fromContestInvitation(updatedInvitation);
    }

    @Override
    public void cancelInvitation(Long invitationId) {
        ContestInvitation invitation = contestInvitationRepository.findById(invitationId)
                .orElseThrow(() -> new ContestInvitationNotFoundException(invitationId));
        
        contestInvitationRepository.delete(invitation);
    }
}
