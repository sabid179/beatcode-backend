package com.beat_code.demo.dto.testCaseDTOs;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestCaseRequestDto {

    private Long problemId;

    private Long contributorId;
    private String inputText;
    private String outputText;
    private Boolean isSample;
}
