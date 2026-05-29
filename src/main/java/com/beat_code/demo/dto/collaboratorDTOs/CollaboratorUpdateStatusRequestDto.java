package com.beat_code.demo.dto.collaboratorDTOs;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CollaboratorUpdateStatusRequestDto {

    private CollaboratorStatus status;
}
