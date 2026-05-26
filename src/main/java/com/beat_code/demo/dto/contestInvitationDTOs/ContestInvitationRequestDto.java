package com.beat_code.demo.dto.contestInvitationDTOs;

import com.beat_code.demo.model.enums.InvitationStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContestInvitationRequestDto {

    private Long contestId;
    private Long userId;

    private InvitationStatus invitationStatus;

    private Long invitedById;
}
