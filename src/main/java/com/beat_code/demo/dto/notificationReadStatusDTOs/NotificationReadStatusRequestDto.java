package com.beat_code.demo.dto.notificationReadStatusDTOs;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationReadStatusRequestDto {

    private Long id;

    private Long notificationId;

    private Long userId;

    private Long statusId;
}
