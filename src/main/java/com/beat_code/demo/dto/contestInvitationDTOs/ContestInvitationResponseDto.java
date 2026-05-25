package com.beat_code.demo.dto.contestInvitationDTOs;

import com.beat_code.demo.dto.contestDTOs.ContestResponseDto;
import com.beat_code.demo.dto.userDTOs.UserResponseDto;

import com.beat_code.demo.model.ContestInvitation;

import com.beat_code.demo.model.enums.InvitationStatus;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ContestInvitationResponseDto {

    private Long id;

    private ContestResponseDto contest;
    private UserResponseDto user;

    private InvitationStatus invitationStatus;
    private UserResponseDto invitedBy;

    private LocalDateTime invitationDateTime;

    public static ContestInvitationResponseDto fromContestInvitation(ContestInvitation contestInvitation) {
        ContestInvitationResponseDto responseDto = new ContestInvitationResponseDto();
        responseDto.id = contestInvitation.getId();
        responseDto.contest = contestInvitation.getContest() != null?
                ContestResponseDto.fromContest(contestInvitation.getContest())
        : null;
        responseDto.user = contestInvitation.getUser() != null?
                UserResponseDto.fromUser(contestInvitation.getUser())
        : null;
        responseDto.invitationStatus = contestInvitation.getInvitationStatus();
        responseDto.invitedBy = contestInvitation.getInvitedBy() != null?
                UserResponseDto.fromUser(contestInvitation.getInvitedBy())
        : null;
        responseDto.invitationDateTime = contestInvitation.getInvitationDateTime();
        return responseDto;
    }
}
