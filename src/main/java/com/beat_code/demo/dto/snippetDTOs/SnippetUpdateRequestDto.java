package com.beat_code.demo.dto.snippetDTOs;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SnippetUpdateRequestDto {

    private String snippetTitle;
    private String languageCode;
    private String snippetCode;
}

