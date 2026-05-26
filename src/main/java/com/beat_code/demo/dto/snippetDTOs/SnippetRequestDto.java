package com.beat_code.demo.dto.snippetDTOs;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SnippetRequestDto {

    private Long id;

    private Long ownerId;

    private String snippetTitle;

    private String languageCode;

    private String snippetCode;

    private LocalDateTime createdAt;

    private LocalDateTime lastUpdatedAt;
}
