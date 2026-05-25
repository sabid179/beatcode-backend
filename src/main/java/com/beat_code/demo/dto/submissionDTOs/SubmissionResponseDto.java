package com.beat_code.demo.dto.submissionDTOs;

import com.beat_code.demo.dto.contestDTOs.ContestResponseDto;
import com.beat_code.demo.dto.problemDTOs.ProblemResponseDto;
import com.beat_code.demo.dto.userDTOs.UserResponseDto;

import com.beat_code.demo.model.Submission;

import com.beat_code.demo.model.enums.Verdict;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SubmissionResponseDto {

    private Long id;

    private ProblemResponseDto problem;
    private ContestResponseDto contest;

    private UserResponseDto user;

    private String languageCode;
    private String solutionCode;

    private LocalDateTime submittedAt;
    private Verdict verdict;

    private Long executionTime;
    private Integer memoryUsage;

    public static SubmissionResponseDto fromSubmission(Submission submission) {
        SubmissionResponseDto responseDto = new SubmissionResponseDto();
        responseDto.id = submission.getId();
        responseDto.problem = submission.getProblem() != null?
                ProblemResponseDto.fromProblem(submission.getProblem())
        : null;
        responseDto.contest = submission.getContest() != null?
                ContestResponseDto.fromContest(submission.getContest())
        : null;
        responseDto.user = submission.getUser() != null?
                UserResponseDto.fromUser(submission.getUser())
        : null;
        responseDto.languageCode = submission.getLanguageCode();
        responseDto.solutionCode = submission.getSolutionCode();
        responseDto.submittedAt = submission.getSubmittedAt();
        responseDto.verdict = submission.getVerdict();
        responseDto.executionTime = submission.getExecutionTime();
        responseDto.memoryUsage = submission.getMemoryUsage();
        return responseDto;
    }
}
