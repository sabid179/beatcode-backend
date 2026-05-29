package com.beat_code.demo.service;

import com.beat_code.demo.dto.contestClarificationDTOs.ContestClarificationAskRequestDto;
import com.beat_code.demo.dto.contestClarificationDTOs.ContestClarificationReplyRequestDto;
import com.beat_code.demo.dto.contestClarificationDTOs.ContestClarificationResponseDto;

import java.util.List;

public interface ContestClarificationService {

    ContestClarificationResponseDto askForClarification(
            ContestClarificationAskRequestDto contestClarificationRequestDto
    );

    List<ContestClarificationResponseDto> getAllClarificationsOfAContest(
            Long contestId
    );

    ContestClarificationResponseDto clarifyContestantQuery(
            Long id,
            ContestClarificationReplyRequestDto replyRequestDto
    );
}
