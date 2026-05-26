package com.beat_code.demo.dto.massAccountCreationRequestDTOs;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MassAccountCreationRequestRequestDto {

    private Long id;

    private Long contestId;

    private Integer requiredAccounts;

    private String csv;

    private String requestLetter;

    private LocalDateTime requestDateTime;

    private Long requestStatusId;
}
