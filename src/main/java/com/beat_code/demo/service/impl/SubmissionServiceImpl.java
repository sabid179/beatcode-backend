package com.beat_code.demo.service.impl;

import com.beat_code.demo.dto.submissionDTOs.SubmissionRequestDto;
import com.beat_code.demo.dto.submissionDTOs.SubmissionResponseDto;

import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ContestNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ProblemNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.SubmissionNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.UserNotFoundException;

import com.beat_code.demo.model.Contest;
import com.beat_code.demo.model.Problem;
import com.beat_code.demo.model.Submission;
import com.beat_code.demo.model.User;

import com.beat_code.demo.repository.ContestRepository;
import com.beat_code.demo.repository.ProblemRepository;
import com.beat_code.demo.repository.SubmissionRepository;
import com.beat_code.demo.repository.UserRepository;

import com.beat_code.demo.service.SubmissionService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SubmissionServiceImpl implements SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final ProblemRepository problemRepository;
    private final ContestRepository contestRepository;
    private final UserRepository userRepository;

    @Override
    public SubmissionResponseDto createSubmission(SubmissionRequestDto submissionRequestDto) {
        Problem problem = problemRepository.findById(submissionRequestDto.getProblemId())
                .orElseThrow(() -> new ProblemNotFoundException(submissionRequestDto.getProblemId()));

        User user = userRepository.findById(submissionRequestDto.getUserId())
                .orElseThrow(() -> new UserNotFoundException(submissionRequestDto.getUserId()));

        Contest contest = null;
        if (submissionRequestDto.getContestId() != null) {
            contest = contestRepository.findById(submissionRequestDto.getContestId())
                    .orElseThrow(() ->new ContestNotFoundException(submissionRequestDto.getContestId()));
        }

        Submission submission = new Submission();
        submission.setProblem(problem);
        submission.setContest(contest);
        submission.setUser(user);
        submission.setLanguageCode(submissionRequestDto.getLanguageCode());
        submission.setSolutionCode(submissionRequestDto.getSolutionCode());
        submission.setVerdict(submissionRequestDto.getVerdict());
        submission.setExecutionTime(submissionRequestDto.getExecutionTime());
        submission.setMemoryUsage(submissionRequestDto.getMemoryUsage());
        submission.setSubmittedAt(LocalDateTime.now());

        Submission savedSubmission = submissionRepository.save(submission);
        return SubmissionResponseDto.fromSubmission(savedSubmission);
    }

    @Override
    public SubmissionResponseDto getSubmission(Long id) {
        Submission submission = submissionRepository.findById(id)
                .orElseThrow(() -> new SubmissionNotFoundException(id));
        return SubmissionResponseDto.fromSubmission(submission);
    }

    @Override
    public List<SubmissionResponseDto> getAllSubmissions() {
        return submissionRepository.findAll()
                .stream()
                .map(SubmissionResponseDto::fromSubmission)
                .toList();
    }

    @Override
    public List<SubmissionResponseDto> getAllSubmissionsOfAUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException(userId);
        }

        return submissionRepository.findByUser_Id(userId)
                .stream()
                .map(SubmissionResponseDto::fromSubmission)
                .toList();
    }

}
