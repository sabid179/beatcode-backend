package com.beat_code.demo.service.impl;

import com.beat_code.demo.dto.contestInvitationDTOs.ContestInvitationResponseDto;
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
    public ContestInvitationResponseDto sendInvitation(Long contestId, Long userId, Long invitedById) {
        Contest contest = contestRepository.findById(contestId)
                .orElseThrow(() -> new ContestNotFoundException(contestId));
        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        
        User invitedBy = userRepository.findById(invitedById)
                .orElseThrow(() -> new UserNotFoundException(invitedById));
        
        if (contestInvitationRepository.existsByContestIdAndUserId(contestId, userId)) {
            throw new ContestInvitationAlreadyExistsException(contestId, userId);
        }
        
        ContestInvitation invitation = new ContestInvitation();
        invitation.setContest(contest);
        invitation.setUser(user);
        invitation.setInvitedBy(invitedBy);
        invitation.setInvitationStatus(InvitationStatus.PENDING);
        
        ContestInvitation UpdatedInvitation = contestInvitationRepository.save(invitation);
        return ContestInvitationResponseDto.fromContestInvitation(UpdatedInvitation);
    }

    @Override
    public List<ContestInvitationResponseDto> getContestInvitations(Long contestId) {
        contestRepository.findById(contestId)
                .orElseThrow(() -> new ContestNotFoundException(contestId));
        
        return contestInvitationRepository.findByContestId(contestId)
                .stream()
                .map(ContestInvitationResponseDto::fromContestInvitation)
                .toList();
    }

    @Override
    public List<ContestInvitationResponseDto> getUserInvitations(Long userId) {
        userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        
        return contestInvitationRepository.findByUserId(userId)
                .stream()
                .map(ContestInvitationResponseDto::fromContestInvitation)
                .toList();
    }

    @Override
    public ContestInvitationResponseDto updateInvitationStatus(Long invitationId, InvitationStatus status) {
        ContestInvitation invitation = contestInvitationRepository.findById(invitationId)
                .orElseThrow(() -> new ContestInvitationNotFoundException(invitationId));
        
        invitation.setInvitationStatus(status);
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
