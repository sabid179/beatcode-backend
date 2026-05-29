package com.beat_code.demo.service.impl;

import com.beat_code.demo.dto.testCaseDTOs.TestCaseRequestDto;
import com.beat_code.demo.dto.testCaseDTOs.TestCaseResponseDto;
import com.beat_code.demo.dto.testCaseDTOs.TestCaseUpdateRequestDto;

import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ProblemNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.TestCaseNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.UserNotFoundException;

import com.beat_code.demo.model.Problem;
import com.beat_code.demo.model.TestCase;
import com.beat_code.demo.model.User;

import com.beat_code.demo.repository.ProblemRepository;
import com.beat_code.demo.repository.TestCaseRepository;
import com.beat_code.demo.repository.UserRepository;

import com.beat_code.demo.service.TestCaseService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TestCaseServiceImpl implements TestCaseService {

    private final TestCaseRepository testCaseRepository;
    private final ProblemRepository problemRepository;
    private final UserRepository userRepository;

    @Override
    public TestCaseResponseDto createTestCase(TestCaseRequestDto testCaseRequestDto) {
        Problem problem = problemRepository.findById(
                testCaseRequestDto.getProblemId()
        ).orElseThrow(
                () -> new ProblemNotFoundException(testCaseRequestDto.getProblemId())
        );

        User contributor = userRepository.findById(
                testCaseRequestDto.getContributorId()
        ).orElseThrow(
                () -> new UserNotFoundException(testCaseRequestDto.getContributorId())
        );

        TestCase testCase = new TestCase();
        testCase.setProblem(problem);
        testCase.setContributor(contributor);
        testCase.setInputText(testCaseRequestDto.getInputText());
        testCase.setOutputText(testCaseRequestDto.getOutputText());
        testCase.setIsSample(testCaseRequestDto.getIsSample());

        TestCase saved = testCaseRepository.save(testCase);
        return TestCaseResponseDto.fromTestCase(saved);
    }

    @Override
    public TestCaseResponseDto getASingleTestCase(Long id) {
        TestCase testCase = testCaseRepository.findById(id)
                .orElseThrow(
                        () -> new TestCaseNotFoundException(id)
                );
        return TestCaseResponseDto.fromTestCase(testCase);
    }

    @Override
    public List<TestCaseResponseDto> getAllTestCasesOfAProblem(Long problemId) {
        List<TestCase> testCaseList =
                testCaseRepository.findByProblem_Id(problemId);
        return testCaseList
                .stream()
                .map(TestCaseResponseDto::fromTestCase)
                .toList();
    }

    @Override
    public TestCaseResponseDto updateATestCase(Long id, TestCaseUpdateRequestDto testCaseUpdateRequestDto) {
        TestCase testCase = testCaseRepository.findById(id)
                .orElseThrow(
                        () -> new TestCaseNotFoundException(id)
                );

        if (testCaseUpdateRequestDto.getInputText() != null) {
            testCase.setInputText(testCaseUpdateRequestDto.getInputText());
        }

        if (testCaseUpdateRequestDto.getOutputText() != null) {
            testCase.setOutputText(testCaseUpdateRequestDto.getOutputText());
        }

        if (testCaseUpdateRequestDto.getIsSample() != null) {
            testCase.setIsSample(testCaseUpdateRequestDto.getIsSample());
        }

        TestCase updatedTestCase = testCaseRepository.save(testCase);
        return TestCaseResponseDto.fromTestCase(updatedTestCase);
    }

    @Override
    public void deleteATestCase(Long id) {
        if (!testCaseRepository.existsById(id)) {
            throw new TestCaseNotFoundException(id);
        }
        testCaseRepository.deleteById(id);
    }

    @Override
    public void deleteAllTestCasesOfAProblem(Long problemId) {
        testCaseRepository.deleteByProblem_Id(problemId);
    }

}
