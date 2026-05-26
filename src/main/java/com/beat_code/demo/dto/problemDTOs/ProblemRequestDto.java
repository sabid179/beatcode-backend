package com.beat_code.demo.dto.problemDTOs;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProblemRequestDto {

    private Long id;

    private Long setterId;

    private String problemTitle;

    private Long timeLimitMs;

    private Integer memoryLimitMb;

    private String problemStatement;

    private String inputConstraints;

    private String outputConstraints;

    private String notes;

    private String hints;

    private Long difficultyId;

    private String solutionTutorial;

    private Long statusId;

    private LocalDateTime createdAt;

    private LocalDateTime lastUpdatedAt;
}
