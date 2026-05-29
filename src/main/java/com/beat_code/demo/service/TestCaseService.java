package com.beat_code.demo.service;

import com.beat_code.demo.dto.testCaseDTOs.TestCaseRequestDto;
import com.beat_code.demo.dto.testCaseDTOs.TestCaseResponseDto;
import com.beat_code.demo.dto.testCaseDTOs.TestCaseUpdateRequestDto;

import java.util.List;

public interface TestCaseService {

    TestCaseResponseDto createTestCase(TestCaseRequestDto testCaseRequestDto);

    TestCaseResponseDto getASingleTestCase(Long id);

    List<TestCaseResponseDto> getAllTestCasesOfAProblem(Long problemId);

    TestCaseResponseDto updateATestCase(
            Long id,
            TestCaseUpdateRequestDto testCaseUpdateRequestDto
    );

    void deleteATestCase(Long id);

    void deleteAllTestCasesOfAProblem(Long problemId);

}
