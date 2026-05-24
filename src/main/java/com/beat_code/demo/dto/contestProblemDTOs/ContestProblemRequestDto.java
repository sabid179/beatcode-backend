package com.beat_code.demo.dto.contestProblemDTOs;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContestProblemRequestDto {

    private Long contestId;
    private Long problemId;
}
