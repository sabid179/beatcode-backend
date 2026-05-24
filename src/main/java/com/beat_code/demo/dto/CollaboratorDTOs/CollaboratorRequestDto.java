package com.beat_code.demo.dto.CollaboratorDTOs;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CollaboratorRequestDto {

    private ResourceType resourceType;

    private Long problemId;
    private Long contestId;
    private Long collaboratorId;

    private CollaboratorStatus status;
}
