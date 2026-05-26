package com.beat_code.demo.dto.testCaseDTOs;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestCaseRequestDto {

    private Long id;

    private Long problemId;

    private Long contributorId;

    private String inputText;

    private String outputText;

    private Boolean isSample;

    private LocalDateTime createdAt;
}
