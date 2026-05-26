package com.beat_code.demo.dto.contestClarificationDTOs;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContestClarificationRequestDto {

    private Long contestId;
    private Long contestantId;

    private String queryText;
    private String clarificationText;

    private Long clarifiedById;
}
