package com.beat_code.demo.service;

import com.beat_code.demo.dto.notificationDTOs.NotificationRequestDto;
import com.beat_code.demo.dto.notificationDTOs.NotificationResponseDto;

import java.util.List;

public interface NotificationService {

    NotificationResponseDto createNotification(NotificationRequestDto notificationRequestDto);

    NotificationResponseDto getNotification(Long id);

    List<NotificationResponseDto> getAllNotifications();

    List<NotificationResponseDto> getAllNotificationsOfAUser(Long userId);

    NotificationResponseDto updateNotification(Long id, NotificationRequestDto notificationRequestDto);

    void deleteNotification(Long id);
}
