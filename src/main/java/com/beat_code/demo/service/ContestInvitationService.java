package com.beat_code.demo.service;

import com.beat_code.demo.dto.contestInvitationDTOs.ContestInvitationResponseDto;
import com.beat_code.demo.model.enums.InvitationStatus;

import java.util.List;

public interface ContestInvitationService {
    
    ContestInvitationResponseDto sendInvitation(Long contestId, Long userId, Long invitedById);
    
    List<ContestInvitationResponseDto> getUserInvitations(Long userId);
    
    ContestInvitationResponseDto updateInvitationStatus(Long invitationId, InvitationStatus status);
}
