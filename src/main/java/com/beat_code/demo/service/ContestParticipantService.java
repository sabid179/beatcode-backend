package com.beat_code.demo.service;

import com.beat_code.demo.dto.contestDTOs.ContestResponseDto;

import com.beat_code.demo.dto.contestParticipantDTOs.ContestParticipantRequestDto;
import com.beat_code.demo.dto.contestParticipantDTOs.ContestParticipantResponseDto;
import com.beat_code.demo.dto.contestParticipantDTOs.ContestParticipantRoleChangeRequestDto;

import java.util.List;

public interface ContestParticipantService {
    
    List<ContestParticipantResponseDto> getContestParticipants(Long contestId);
    
    ContestParticipantResponseDto addParticipantToContest(
            ContestParticipantRequestDto contestParticipantRequestDto
    );
    
    ContestParticipantResponseDto updateParticipantRoleById(
            Long participantId,
            ContestParticipantRoleChangeRequestDto contestParticipantRoleChangeRequestDto
    );
    
    void removeParticipantById(Long participantId);
}
