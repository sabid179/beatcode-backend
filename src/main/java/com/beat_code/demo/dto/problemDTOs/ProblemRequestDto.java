package com.beat_code.demo.dto.problemDTOs;

import com.beat_code.demo.model.enums.ProblemDifficulty;
import com.beat_code.demo.model.enums.ProblemStatus;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProblemRequestDto {

    private Long setterId;

    private String problemTitle;
    private Long timeLimitMs;
    private Integer memoryLimitMb;
    private String problemStatement;
    private String inputConstraints;
    private String outputConstraints;
    private String notes;
    private String hints;
    private ProblemDifficulty difficulty;
    private String solutionTutorial;

    private ProblemStatus status;
}
