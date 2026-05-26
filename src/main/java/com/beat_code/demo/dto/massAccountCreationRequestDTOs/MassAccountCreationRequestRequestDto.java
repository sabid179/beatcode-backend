package com.beat_code.demo.dto.massAccountCreationRequestDTOs;

import com.beat_code.demo.model.enums.RequestStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MassAccountCreationRequestRequestDto {

    private Long contestId;
    private Integer requiredAccounts;

    private String csv;
    private String requestLetter;

    private RequestStatus requestStatus;
}
