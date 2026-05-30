package com.beat_code.demo.dto.contestInvitationDTOs;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContestInvitationRequestDto {

    private Long contestId;
    private Long userId;
    private Long invitedById;
}
