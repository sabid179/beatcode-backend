package com.beat_code.demo.dto.notificationDTOs;

import com.beat_code.demo.model.enums.NotificationType;
import com.beat_code.demo.model.enums.TargetReceiver;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationRequestDto {

    private TargetReceiver targetReceiver;

    private Long userId;
    private Long contestId;
    private Long setterId;

    private NotificationType notificationType;
    private String notificationTitle;
    private String notificationBody;
    private String actionUrl;
}
