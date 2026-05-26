package com.beat_code.demo.dto.notificationDTOs;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationRequestDto {

    private Long id;

    private Long targetReceiverId;

    private Long userId;

    private Long contestId;

    private Long setterId;

    private Long notificationTypeId;

    private String notificationTitle;

    private String notificationBody;

    private LocalDateTime createdAt;
}
