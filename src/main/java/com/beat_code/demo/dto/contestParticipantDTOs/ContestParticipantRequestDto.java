package com.beat_code.demo.dto.contestParticipantDTOs;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContestParticipantRequestDto {

    private Long id;

    private Long contestId;

    private Long participantId;

    private Long participantRoleId;

    private LocalDateTime joinedAt;
}
