package com.beat_code.demo.dto.contestClarificationDTOs;

import com.beat_code.demo.dto.contestDTOs.ContestResponseDto;
import com.beat_code.demo.dto.userDTOs.UserResponseDto;

import com.beat_code.demo.model.ContestClarification;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ContestClarificationResponseDto {

    private Long id;

    private ContestResponseDto contest;
    private UserResponseDto contestant;

    private String queryText;
    private String clarificationText;

    private UserResponseDto clarifiedBy;

    private LocalDateTime queryDateTime;

    public static ContestClarificationResponseDto fromContestClarification(ContestClarification contestClarification) {
        ContestClarificationResponseDto responseDto = new ContestClarificationResponseDto();
        responseDto.id = contestClarification.getId();
        responseDto.contest = contestClarification.getContest() != null?
                ContestResponseDto.fromContest(contestClarification.getContest())
        : null;
        responseDto.contestant = contestClarification.getContestant() != null?
                UserResponseDto.fromUser(contestClarification.getContestant())
        : null;
        responseDto.queryText = contestClarification.getQueryText();
        responseDto.clarificationText = contestClarification.getClarificationText();
        responseDto.clarifiedBy = contestClarification.getClarifiedBy() != null?
                UserResponseDto.fromUser(contestClarification.getClarifiedBy())
        : null;
        responseDto.queryDateTime = contestClarification.getQueryDateTime();
        return responseDto;
    }
}
