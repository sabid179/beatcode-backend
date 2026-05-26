package com.beat_code.demo.dto.submissionDTOs;

import com.beat_code.demo.model.enums.Verdict;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubmissionRequestDto {

    private Long problemId;
    private Long contestId;
    private Long userId;

    private String languageCode;
    private String solutionCode;

    private Verdict verdict;

    private Long executionTime;
    private Integer memoryUsage;
}
