package com.beat_code.demo.service.impl;

import com.beat_code.demo.dto.submissionDTOs.SubmissionRequestDto;
import com.beat_code.demo.dto.submissionDTOs.SubmissionResponseDto;

import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ContestNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ProblemNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.SubmissionNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.UserNotFoundException;

import com.beat_code.demo.model.*;

import com.beat_code.demo.model.enums.ProblemDifficulty;
import com.beat_code.demo.model.enums.Verdict;
import com.beat_code.demo.repository.*;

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
    private final ProfileRepository profileRepository;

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

        if (submissionRequestDto.getVerdict() == Verdict.ACCEPTED) {
            Profile profile = profileRepository.findByUser_Id(user.getId());
            if (problem.getDifficulty() == ProblemDifficulty.EASY) {
                profile.setSolvePoints(profile.getSolvePoints() + 10);
            } else if (problem.getDifficulty() == ProblemDifficulty.MEDIUM) {
                profile.setSolvePoints(profile.getSolvePoints() + 20);
            } else {
                profile.setSolvePoints(profile.getSolvePoints() + 30);
            }
            profileRepository.save(profile);
        }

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
