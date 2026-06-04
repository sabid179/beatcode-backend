package com.beat_code.demo.controller;

import com.beat_code.demo.dto.testCaseDTOs.TestCaseRequestDto;
import com.beat_code.demo.dto.testCaseDTOs.TestCaseResponseDto;
import com.beat_code.demo.dto.testCaseDTOs.TestCaseUpdateRequestDto;

import com.beat_code.demo.service.TestCaseService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/testcases")
@RequiredArgsConstructor
public class TestCaseController {

    private final TestCaseService testCaseService;

    @PostMapping
    public ResponseEntity<TestCaseResponseDto> createTestCase(
            @RequestBody TestCaseRequestDto testCaseRequestDto
            ) {
        TestCaseResponseDto responseDto = testCaseService.createTestCase(testCaseRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TestCaseResponseDto> getASingleTestCase(
            @PathVariable Long id
    ) {
        TestCaseResponseDto responseDto = testCaseService.getASingleTestCase(id);
        return ResponseEntity.ok(responseDto);
    }

    @PatchMapping("{id}")
    public ResponseEntity<TestCaseResponseDto> updateTestCase(
            @PathVariable Long id,
            @RequestBody TestCaseUpdateRequestDto testCaseUpdateRequestDto
    ) {
        TestCaseResponseDto responseDto = testCaseService.updateATestCase(id, testCaseUpdateRequestDto);
        return ResponseEntity.ok(responseDto);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteATestCase(
            @PathVariable Long id
    ) {
        testCaseService.deleteATestCase(id);
        return ResponseEntity.noContent().build();
    }

}
