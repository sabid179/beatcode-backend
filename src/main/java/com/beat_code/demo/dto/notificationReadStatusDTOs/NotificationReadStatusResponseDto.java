package com.beat_code.demo.dto.notificationReadStatusDTOs;

import com.beat_code.demo.dto.notificationDTOs.NotificationResponseDto;
import com.beat_code.demo.dto.userDTOs.UserResponseDto;

import com.beat_code.demo.model.NotificationReadStatus;

import com.beat_code.demo.model.enums.ReadStatus;

import lombok.*;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class NotificationReadStatusResponseDto {

    private Long id;

    private NotificationResponseDto notification;

    private UserResponseDto user;

    private ReadStatus status;

    public static NotificationReadStatusResponseDto fromNotificationReadStatus(NotificationReadStatus notificationReadStatus) {
        NotificationReadStatusResponseDto responseDto = new NotificationReadStatusResponseDto();
        responseDto.id = notificationReadStatus.getId();
        responseDto.notification = notificationReadStatus.getNotification() != null?
                NotificationResponseDto.fromNotification(notificationReadStatus.getNotification())
        : null;
        responseDto.user = notificationReadStatus.getUser() != null?
                UserResponseDto.fromUser(notificationReadStatus.getUser())
        : null;
        responseDto.status = notificationReadStatus.getStatus();
        return responseDto;
    }
}
