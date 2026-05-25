package com.beat_code.demo.dto.contestParticipantDTOs;

import com.beat_code.demo.dto.contestDTOs.ContestResponseDto;
import com.beat_code.demo.dto.userDTOs.UserResponseDto;

import com.beat_code.demo.model.ContestParticipant;

import com.beat_code.demo.model.enums.ParticipantRole;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ContestParticipantResponseDto {

    private Long id;

    private ContestResponseDto contest;

    private UserResponseDto participant;
    private ParticipantRole participantRole;

    private LocalDateTime joinedAt;

    public static ContestParticipantResponseDto fromContestParticipant(ContestParticipant contestParticipant) {
        ContestParticipantResponseDto responseDto = new ContestParticipantResponseDto();
        responseDto.id = contestParticipant.getId();
        responseDto.contest = contestParticipant.getContest() != null?
                ContestResponseDto.fromContest(contestParticipant.getContest())
        : null;
        responseDto.participant = contestParticipant.getParticipant() != null?
                UserResponseDto.fromUser(contestParticipant.getParticipant())
        : null;
        responseDto.participantRole = contestParticipant.getParticipantRole();
        responseDto.joinedAt = contestParticipant.getJoinedAt();
        return responseDto;
    }
}
