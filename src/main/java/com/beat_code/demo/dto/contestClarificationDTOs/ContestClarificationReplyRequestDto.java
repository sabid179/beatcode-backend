package com.beat_code.demo.dto.contestClarificationDTOs;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContestClarificationReplyRequestDto {

    private String clarificationText;
    private Long clarifiedById;
}
