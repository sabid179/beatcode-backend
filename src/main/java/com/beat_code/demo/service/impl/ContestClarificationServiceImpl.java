package com.beat_code.demo.service.impl;

import com.beat_code.demo.dto.contestClarificationDTOs.ContestClarificationAskRequestDto;
import com.beat_code.demo.dto.contestClarificationDTOs.ContestClarificationReplyRequestDto;
import com.beat_code.demo.dto.contestClarificationDTOs.ContestClarificationResponseDto;

import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ContestClarificationNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ContestNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.UserNotFoundException;

import com.beat_code.demo.model.Contest;
import com.beat_code.demo.model.ContestClarification;
import com.beat_code.demo.model.User;

import com.beat_code.demo.repository.ContestClarificationRepository;
import com.beat_code.demo.repository.ContestRepository;
import com.beat_code.demo.repository.UserRepository;

import com.beat_code.demo.service.ContestClarificationService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContestClarificationServiceImpl implements ContestClarificationService {

    private final ContestClarificationRepository contestClarificationRepository;
    private final ContestRepository contestRepository;
    private final UserRepository userRepository;

    @Override
    public ContestClarificationResponseDto askForClarification(
            ContestClarificationAskRequestDto contestClarificationAskRequestDto
    ) {
        Contest contest = contestRepository.findById(
                contestClarificationAskRequestDto.getContestId()
        ).orElseThrow(
                () -> new ContestNotFoundException(contestClarificationAskRequestDto.getContestId())
        );

        User contestant = userRepository.findById(
                contestClarificationAskRequestDto.getContestantId()
        ).orElseThrow(
                () -> new UserNotFoundException(contestClarificationAskRequestDto.getContestantId())
        );

        ContestClarification contestClarification = new ContestClarification();

        contestClarification.setContest(contest);
        contestClarification.setContestant(contestant);
        contestClarification.setQueryText(
                contestClarificationAskRequestDto.getQueryText()
        );

        ContestClarification saved = contestClarificationRepository.save(contestClarification);
        return ContestClarificationResponseDto.fromContestClarification(saved);
    }

    @Override
    public List<ContestClarificationResponseDto> getAllClarificationsOfAContest(Long contestId) {
        List<ContestClarification> contestClarifications
                = contestClarificationRepository.findByContest_Id(contestId);
        return contestClarifications
                .stream()
                .map(ContestClarificationResponseDto::fromContestClarification)
                .toList();
    }

    @Override
    public ContestClarificationResponseDto clarifyContestantQuery(
            Long id,
            ContestClarificationReplyRequestDto replyRequestDto
    ) {
        ContestClarification contestClarification =
                contestClarificationRepository.findById(id)
                        .orElseThrow(
                        () -> new ContestClarificationNotFoundException(id)
                );

        User clarifiedBy =
                userRepository.findById(replyRequestDto.getClarifiedById())
                        .orElseThrow(
                        () -> new UserNotFoundException(replyRequestDto.getClarifiedById())
                );

        if (replyRequestDto.getClarificationText() != null) {
            contestClarification.setClarificationText(replyRequestDto.getClarificationText());
        }

        contestClarification.setClarifiedBy(clarifiedBy);

        ContestClarification clarifiedClarification =
                contestClarificationRepository.save(contestClarification);
        return ContestClarificationResponseDto.fromContestClarification(clarifiedClarification);
    }

}
