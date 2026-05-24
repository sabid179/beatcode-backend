package com.beat_code.demo.dto.contestProblemDTOs;

import com.beat_code.demo.model.Contest;
import com.beat_code.demo.model.ContestProblem;
import com.beat_code.demo.model.Problem;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ContestProblemResponseDto {

    private Long id;

    private Contest contest;
    private Problem problem;

    private LocalDateTime problemAddedAt;

    public static ContestProblemResponseDto fromContestProblem(ContestProblem contestProblem) {
        ContestProblemResponseDto responseDto = new ContestProblemResponseDto();
        responseDto.id = contestProblem.getId();
        responseDto.contest = contestProblem.getContest();
        responseDto.problem = contestProblem.getProblem();
        responseDto.problemAddedAt = contestProblem.getProblemAddedAt();
        return responseDto;
    }
}
