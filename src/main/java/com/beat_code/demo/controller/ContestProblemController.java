package com.beat_code.demo.controller;

import com.beat_code.demo.dto.contestProblemDTOs.ContestProblemRequestDto;
import com.beat_code.demo.dto.contestProblemDTOs.ContestProblemResponseDto;
import com.beat_code.demo.service.ContestProblemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contests/{contestId}/problems")
public class ContestProblemController {

    private final ContestProblemService contestProblemService;

    public ContestProblemController(ContestProblemService contestProblemService) {
        this.contestProblemService = contestProblemService;
    }

    @GetMapping
    public ResponseEntity<List<ContestProblemResponseDto>> getContestProblems(
            @PathVariable Long contestId) {
        List<ContestProblemResponseDto> problems = contestProblemService.getContestProblems(contestId);
        return ResponseEntity.ok(problems);
    }

    @PostMapping
    public ResponseEntity<ContestProblemResponseDto> addProblemToContest(
            @PathVariable Long contestId,
            @RequestBody ContestProblemRequestDto requestDto) {
        ContestProblemResponseDto contestProblem = contestProblemService.addProblemToContest(
                contestId, 
                requestDto.getProblemId()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(contestProblem);
    }

    @DeleteMapping("/{problemId}")
    public ResponseEntity<Void> removeProblemFromContest(
            @PathVariable Long contestId,
            @PathVariable Long problemId) {
        contestProblemService.removeProblemFromContest(contestId, problemId);
        return ResponseEntity.noContent().build();
    }
}
