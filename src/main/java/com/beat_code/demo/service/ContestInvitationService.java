package com.beat_code.demo.service;

import com.beat_code.demo.dto.contestInvitationDTOs.ContestInvitationRequestDto;
import com.beat_code.demo.dto.contestInvitationDTOs.ContestInvitationResponseDto;
import com.beat_code.demo.dto.contestInvitationDTOs.ContestInvitationUpdateStatusRequestDto;
import com.beat_code.demo.model.enums.InvitationStatus;

import java.util.List;

public interface ContestInvitationService {
    
    ContestInvitationResponseDto sendInvitation(ContestInvitationRequestDto requestDto);
    
    List<ContestInvitationResponseDto> getContestInvitations(Long contestId);
    
    List<ContestInvitationResponseDto> getUserInvitations(Long userId);
    
    ContestInvitationResponseDto updateInvitationStatus(
            Long invitationId,
            ContestInvitationUpdateStatusRequestDto requestDto
    );
    
    void cancelInvitation(Long invitationId);
}
