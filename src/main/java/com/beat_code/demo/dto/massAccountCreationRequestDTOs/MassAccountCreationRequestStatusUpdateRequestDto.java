package com.beat_code.demo.dto.massAccountCreationRequestDTOs;

import com.beat_code.demo.model.enums.RequestStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MassAccountCreationRequestStatusUpdateRequestDto {

    private RequestStatus requestStatus;
}
