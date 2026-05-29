package com.beat_code.demo.dto.contestClarificationDTOs;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContestClarificationAskRequestDto {

    private Long contestId;
    private Long contestantId;

    private String queryText;
}
