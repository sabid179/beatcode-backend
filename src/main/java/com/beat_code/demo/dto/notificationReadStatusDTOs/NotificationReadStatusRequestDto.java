package com.beat_code.demo.dto.notificationReadStatusDTOs;

import com.beat_code.demo.model.NotificationReadStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationReadStatusRequestDto {

    private Long notificationId;
    private Long userId;
    private NotificationReadStatus notificationReadStatus;
}
