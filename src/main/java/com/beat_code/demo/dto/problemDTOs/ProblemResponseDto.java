package com.beat_code.demo.dto.problemDTOs;

import com.beat_code.demo.dto.userDTOs.UserResponseDto;

import com.beat_code.demo.model.Problem;

import com.beat_code.demo.model.enums.ProblemDifficulty;
import com.beat_code.demo.model.enums.ProblemStatus;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ProblemResponseDto {

    private Long id;

    private UserResponseDto setter;

    private String problemTitle;

    private Long timeLimitMs;
    private Integer memoryLimitMb;

    private ProblemDifficulty difficulty;

    private String problemStatement;
    private String inputConstraints;
    private String outputConstraints;
    private String notes;
    private String hints;
    private String solutionTutorial;

    private ProblemStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime lastUpdatedAt;

    public static ProblemResponseDto fromProblem(Problem problem) {
        ProblemResponseDto responseDto = new ProblemResponseDto();
        responseDto.id = problem.getId();
        responseDto.setter = problem.getSetter() != null?
                UserResponseDto.fromUser(problem.getSetter())
        : null;
        responseDto.problemTitle = problem.getProblemTitle();
        responseDto.timeLimitMs = problem.getTimeLimitMs();
        responseDto.memoryLimitMb = problem.getMemoryLimitMb();
        responseDto.difficulty = problem.getDifficulty();
        responseDto.problemStatement = problem.getProblemStatement();
        responseDto.inputConstraints = problem.getInputConstraints();
        responseDto.outputConstraints = problem.getOutputConstraints();
        responseDto.notes = problem.getNotes();
        responseDto.hints = problem.getNotes();
        responseDto.solutionTutorial = problem.getSolutionTutorial();
        responseDto.status = problem.getStatus();
        responseDto.createdAt = problem.getCreatedAt();
        responseDto.lastUpdatedAt = problem.getLastUpdatedAt();
        return responseDto;
    }
}
