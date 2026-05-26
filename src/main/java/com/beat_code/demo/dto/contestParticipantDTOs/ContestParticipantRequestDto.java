package com.beat_code.demo.dto.contestParticipantDTOs;

import com.beat_code.demo.model.enums.ParticipantRole;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContestParticipantRequestDto {

    private Long contestId;
    private Long participantId;
    private ParticipantRole participantRole;
}
