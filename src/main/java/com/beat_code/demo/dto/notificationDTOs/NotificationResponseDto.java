package com.beat_code.demo.dto.notificationDTOs;

import com.beat_code.demo.dto.contestDTOs.ContestResponseDto;
import com.beat_code.demo.dto.userDTOs.UserResponseDto;

import com.beat_code.demo.model.Notification;

import com.beat_code.demo.model.enums.NotificationType;
import com.beat_code.demo.model.enums.TargetReceiver;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class NotificationResponseDto {

    private Long id;

    private TargetReceiver targetReceiver;

    private UserResponseDto user;
    private ContestResponseDto contest;
    private UserResponseDto setter;

    private NotificationType notificationType;
    private String notificationTitle;
    private String notificationBody;
    private String actionUrl;

    private LocalDateTime createdAt;

    public static NotificationResponseDto fromNotification(Notification notification) {
        NotificationResponseDto responseDto = new NotificationResponseDto();
        responseDto.id = notification.getId();
        responseDto.targetReceiver = notification.getTargetReceiver();
        responseDto.user = notification.getUser() != null?
                UserResponseDto.fromUser(notification.getUser())
        : null;
        responseDto.contest = notification.getContest() != null?
                ContestResponseDto.fromContest(notification.getContest())
        : null;
        responseDto.setter = notification.getSetter() != null?
                UserResponseDto.fromUser(notification.getSetter())
        : null;
        responseDto.notificationType = notification.getNotificationType();
        responseDto.notificationTitle = notification.getNotificationTitle();
        responseDto.notificationBody = notification.getNotificationBody();
        responseDto.actionUrl = notification.getActionUrl();
        responseDto.createdAt = notification.getCreatedAt();
        return responseDto;
    }
}
