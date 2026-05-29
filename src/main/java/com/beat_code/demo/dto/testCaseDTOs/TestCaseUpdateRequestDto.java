package com.beat_code.demo.dto.testCaseDTOs;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestCaseUpdateRequestDto {
    private String inputText;
    private String outputText;
    private Boolean isSample;
}
