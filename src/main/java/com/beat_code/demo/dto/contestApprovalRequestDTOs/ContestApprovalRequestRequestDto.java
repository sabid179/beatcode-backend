package com.beat_code.demo.dto.contestApprovalRequestDTOs;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContestApprovalRequestRequestDto {

    private Long id;

    private Long contestId;

    private String requestLetter;

    private LocalDateTime createdAt;
}
