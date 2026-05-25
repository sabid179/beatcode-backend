package com.beat_code.demo.dto.contestProblemDTOs;

import com.beat_code.demo.dto.contestDTOs.ContestResponseDto;
import com.beat_code.demo.dto.problemDTOs.ProblemResponseDto;

import com.beat_code.demo.model.ContestProblem;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ContestProblemResponseDto {

    private Long id;

    private ContestResponseDto contest;
    private ProblemResponseDto problem;

    private LocalDateTime problemAddedAt;

    public static ContestProblemResponseDto fromContestProblem(ContestProblem contestProblem) {
        ContestProblemResponseDto responseDto = new ContestProblemResponseDto();
        responseDto.id = contestProblem.getId();
        responseDto.contest = contestProblem.getContest() != null?
                ContestResponseDto.fromContest(contestProblem.getContest())
        : null;
        responseDto.problem = contestProblem.getProblem() != null?
                ProblemResponseDto.fromProblem(contestProblem.getProblem())
        : null;
        responseDto.problemAddedAt = contestProblem.getProblemAddedAt();
        return responseDto;
    }
}
