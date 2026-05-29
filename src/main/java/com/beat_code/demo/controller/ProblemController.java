package com.beat_code.demo.controller;

import com.beat_code.demo.dto.collaboratorDTOs.CollaboratorResponseDto;
import com.beat_code.demo.dto.problemDTOs.ProblemRequestDto;
import com.beat_code.demo.dto.problemDTOs.ProblemResponseDto;

import com.beat_code.demo.dto.testCaseDTOs.TestCaseResponseDto;
import com.beat_code.demo.service.CollaboratorService;
import com.beat_code.demo.service.ProblemService;

import com.beat_code.demo.service.TestCaseService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/problems")
@RequiredArgsConstructor
public class ProblemController {

    private final ProblemService problemService;
    private final CollaboratorService collaboratorService;
    private final TestCaseService testCaseService;

    @GetMapping
    public ResponseEntity<List<ProblemResponseDto>> getAllProblems() {
        List<ProblemResponseDto> allProblems = problemService.getAllProblems();
        return ResponseEntity.ok(allProblems);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProblemResponseDto> getProblem(@PathVariable Long id) {
        ProblemResponseDto responseDto = problemService.getProblem(id);
        return ResponseEntity.ok(responseDto);
    }

    @PostMapping
    public ResponseEntity<ProblemResponseDto> createProblem(
            @RequestBody ProblemRequestDto requestDto
            ) {
        ProblemResponseDto createdProblem = problemService.createProblem(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProblem);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProblemResponseDto> updateProblem(
            @PathVariable Long id,
            @RequestBody ProblemRequestDto requestDto
    ) {
        ProblemResponseDto responseDto = problemService.updateProblem(id, requestDto);
        return ResponseEntity.ok(responseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProblem(@PathVariable Long id) {
        problemService.deleteProblem(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/collaborators")
    public ResponseEntity<List<CollaboratorResponseDto>> getProblemCollaborators(
            @PathVariable Long id
    ) {
        List<CollaboratorResponseDto> collaborators =
                collaboratorService.problemCollaborators(id);
        return ResponseEntity.ok(collaborators);
    }

    @GetMapping("/{id}/testcases")
    public ResponseEntity<List<TestCaseResponseDto>> getAllTestCasesOfAProblem(
            @PathVariable Long id
    ) {
        List<TestCaseResponseDto> testCases =
                testCaseService.getAllTestCasesOfAProblem(id);
        return ResponseEntity.ok(testCases);
    }

    @DeleteMapping("{id}/testcases")
    public ResponseEntity<Void> deleteAllTestCasesOfAProblem(
            @PathVariable Long id
    ) {
        testCaseService.deleteAllTestCasesOfAProblem(id);
        return ResponseEntity.noContent().build();
    }

}
