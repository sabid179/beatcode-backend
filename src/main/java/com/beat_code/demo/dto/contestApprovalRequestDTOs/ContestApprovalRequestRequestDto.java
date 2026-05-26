package com.beat_code.demo.dto.contestApprovalRequestDTOs;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContestApprovalRequestRequestDto {

    private Long contestId;
    private String requestLetter;
}
