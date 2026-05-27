package com.beat_code.demo.service;

import com.beat_code.demo.dto.problemDTOs.ProblemRequestDto;
import com.beat_code.demo.dto.problemDTOs.ProblemResponseDto;

import java.util.List;

public interface ProblemService {

    List<ProblemResponseDto> getAllProblems();

    ProblemResponseDto getProblem(Long id);

    ProblemResponseDto createProblem(ProblemRequestDto problemRequestDto);

    ProblemResponseDto updateProblem(Long id, ProblemRequestDto problemRequestDto);

    void deleteProblem(Long id);
}
