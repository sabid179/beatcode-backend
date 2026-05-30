package com.beat_code.demo.service;

import com.beat_code.demo.dto.notificationReadStatusDTOs.NotificationReadStatusResponseDto;

public interface NotificationReadStatusService {

    NotificationReadStatusResponseDto readNotification(Long notificationId, Long userId);

    NotificationReadStatusResponseDto unreadNotification(Long notificationId, Long userId);

    NotificationReadStatusResponseDto getNotificationReadStatus(Long notificationId, Long userId);
}
