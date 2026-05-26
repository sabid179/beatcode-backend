package com.beat_code.demo.dto.snippetDTOs;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SnippetRequestDto {

    private Long ownerId;

    private String snippetTitle;
    private String languageCode;
    private String snippetCode;
}
