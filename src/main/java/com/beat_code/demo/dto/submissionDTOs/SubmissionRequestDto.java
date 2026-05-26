package com.beat_code.demo.dto.submissionDTOs;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubmissionRequestDto {

    private Long id;

    private Long problemId;

    private Long contestId;

    private Long userId;

    private String languageCode;

    private String solutionCode;

    private LocalDateTime submittedAt;

    private Long verdictId;

    private Long executionTime;

    private Integer memoryUsage;
}
