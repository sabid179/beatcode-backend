package com.beat_code.demo.dto.updatesPostDTOs;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdatesPostRequestDto {

    private Long id;

    private Long postTypeId;

    private String postTitle;

    private String postDescription;

    private byte[] image;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
