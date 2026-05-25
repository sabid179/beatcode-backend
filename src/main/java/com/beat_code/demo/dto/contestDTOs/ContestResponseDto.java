package com.beat_code.demo.dto.contestDTOs;

import com.beat_code.demo.dto.userDTOs.UserResponseDto;

import com.beat_code.demo.model.Contest;

import com.beat_code.demo.model.enums.ContestMode;
import com.beat_code.demo.model.enums.HostingStatus;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ContestResponseDto {

    private Long id;

    private UserResponseDto host;
    private String contestTitle;

    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;

    private ContestMode contestMode;
    private HostingStatus hostingStatus;

    private LocalDateTime createdAt;

    public static ContestResponseDto fromContest(Contest contest) {
        ContestResponseDto responseDto = new ContestResponseDto();
        responseDto.id = contest.getId();
        responseDto.host = contest.getHost() != null?
                UserResponseDto.fromUser(contest.getHost())
        : null;
        responseDto.contestTitle = contest.getContestTitle();
        responseDto.startDateTime = contest.getStartDateTime();
        responseDto.endDateTime = contest.getEndDateTime();
        responseDto.contestMode = contest.getContestMode();
        responseDto.hostingStatus = contest.getHostingStatus();
        responseDto.createdAt = contest.getCreatedAt();
        return responseDto;
    }
}
