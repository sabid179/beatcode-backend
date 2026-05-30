package com.beat_code.demo.service;

import com.beat_code.demo.dto.submissionDTOs.SubmissionRequestDto;
import com.beat_code.demo.dto.submissionDTOs.SubmissionResponseDto;

import java.util.List;

public interface SubmissionService {

    SubmissionResponseDto createSubmission(SubmissionRequestDto submissionRequestDto);

    SubmissionResponseDto getSubmission(Long id);

    List<SubmissionResponseDto> getAllSubmissions();

    List<SubmissionResponseDto> getAllSubmissionsOfAUser(Long userId);
}
