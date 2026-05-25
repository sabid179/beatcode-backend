package com.beat_code.demo.dto.testCaseDTOs;

import com.beat_code.demo.dto.problemDTOs.ProblemResponseDto;
import com.beat_code.demo.dto.userDTOs.UserResponseDto;

import com.beat_code.demo.model.TestCase;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class TestCaseResponseDto {

    private Long id;

    private ProblemResponseDto problem;
    private UserResponseDto contributor;

    private String inputText;
    private String outputText;

    private Boolean isSample;

    private LocalDateTime createdAt;

    public static TestCaseResponseDto fromTestCase(TestCase testCase) {
        TestCaseResponseDto responseDto = new TestCaseResponseDto();
        responseDto.id = testCase.getId();
        responseDto.problem = testCase.getProblem() != null?
                ProblemResponseDto.fromProblem(testCase.getProblem())
        : null;
        responseDto.contributor = testCase.getContributor() != null?
                UserResponseDto.fromUser(testCase.getContributor())
        : null;
        responseDto.inputText = testCase.getInputText();
        responseDto.outputText = testCase.getOutputText();
        responseDto.isSample = testCase.getIsSample();
        responseDto.createdAt = testCase.getCreatedAt();
        return responseDto;
    }
}
