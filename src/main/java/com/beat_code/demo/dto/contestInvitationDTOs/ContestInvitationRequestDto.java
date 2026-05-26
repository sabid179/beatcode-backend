package com.beat_code.demo.dto.contestInvitationDTOs;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContestInvitationRequestDto {


    private Long id;

    private Long contestId;

    private Long userId;

    private Long invitationStatusId;

    private Long invitedById;

    private LocalDateTime invitationDateTime;
}
