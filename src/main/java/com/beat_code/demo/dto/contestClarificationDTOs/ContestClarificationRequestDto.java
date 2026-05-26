package com.beat_code.demo.dto.contestClarificationDTOs;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContestClarificationRequestDto {

    private Long id;

    private Long contestId;

    private Long contestantId;

    private String queryText;

    private String clarificationText;

    private Long clarifiedById;

    private LocalDateTime queryDateTime;
}
