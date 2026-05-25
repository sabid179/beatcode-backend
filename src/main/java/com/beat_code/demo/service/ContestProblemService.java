package com.beat_code.demo.service;

import com.beat_code.demo.dto.contestProblemDTOs.ContestProblemResponseDto;

import java.util.List;

public interface ContestProblemService {
    
    List<ContestProblemResponseDto> getContestProblems(Long contestId);
    ContestProblemResponseDto addProblemToContest(Long contestId, Long problemId);
    void removeProblemFromContest(Long contestId, Long problemId);
}
