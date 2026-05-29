package com.beat_code.demo.dto.contestApprovalRequestDTOs;

import com.beat_code.demo.model.enums.HostingStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContestApprovalRequestUpdateStatusRequestDto {
    private HostingStatus status;
}