package com.beat_code.demo.service;

import com.beat_code.demo.dto.contestDTOs.ContestResponseDto;
import com.beat_code.demo.dto.contestParticipantDTOs.ContestParticipantResponseDto;
import com.beat_code.demo.model.enums.ParticipantRole;

import java.util.List;

public interface ContestParticipantService {
    
    List<ContestParticipantResponseDto> getContestParticipants(Long contestId);
    
    ContestParticipantResponseDto addParticipantToContest(Long contestId, Long participantId, ParticipantRole role);
    
    List<ContestResponseDto> getAllContestsOfUser(Long userId);
    
    ContestParticipantResponseDto updateParticipantRoleById(Long participantId, ParticipantRole newRole);
    
    void removeParticipantById(Long participantId);
}
