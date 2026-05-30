package com.beat_code.demo.service.impl;

import com.beat_code.demo.dto.notificationReadStatusDTOs.NotificationReadStatusResponseDto;

import com.beat_code.demo.exception.customExceptions.notFoundExceptions.NotificationNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.UserNotFoundException;

import com.beat_code.demo.model.Notification;
import com.beat_code.demo.model.NotificationReadStatus;
import com.beat_code.demo.model.User;
import com.beat_code.demo.model.enums.ReadStatus;

import com.beat_code.demo.repository.NotificationReadStatusRepository;
import com.beat_code.demo.repository.NotificationRepository;
import com.beat_code.demo.repository.UserRepository;

import com.beat_code.demo.service.NotificationReadStatusService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationReadStatusServiceImpl implements NotificationReadStatusService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;
    private final NotificationReadStatusRepository notificationReadStatusRepository;

    @Override
    public NotificationReadStatusResponseDto readNotification(Long notificationId, Long userId) {

        NotificationReadStatus notificationReadStatus =
                getOrCreateReadStatus(notificationId, userId);

        if (notificationReadStatus.getStatus() != ReadStatus.READ) {
            notificationReadStatus.setStatus(ReadStatus.READ);
            NotificationReadStatus updatedNotificationReadStatus =
                    notificationReadStatusRepository.save(notificationReadStatus);

            return NotificationReadStatusResponseDto.fromNotificationReadStatus(
                    updatedNotificationReadStatus
            );
        }
        return NotificationReadStatusResponseDto.fromNotificationReadStatus(
                notificationReadStatus
        );
    }

    @Override
    public NotificationReadStatusResponseDto unreadNotification(Long notificationId, Long userId) {

        NotificationReadStatus notificationReadStatus =
                getOrCreateReadStatus(notificationId, userId);

        if (notificationReadStatus.getStatus() != ReadStatus.UNREAD) {
            notificationReadStatus.setStatus(ReadStatus.UNREAD);
            NotificationReadStatus updatedNotificationReadStatus =
                    notificationReadStatusRepository.save(notificationReadStatus);

            return NotificationReadStatusResponseDto.fromNotificationReadStatus(
                    updatedNotificationReadStatus
            );
        }
        return NotificationReadStatusResponseDto.fromNotificationReadStatus(
                notificationReadStatus
        );
    }

    @Override
    public NotificationReadStatusResponseDto getNotificationReadStatus(Long notificationId, Long userId) {
                return NotificationReadStatusResponseDto
                        .fromNotificationReadStatus(
                                getOrCreateReadStatus(notificationId, userId)
                        );
    }

    private NotificationReadStatus getOrCreateReadStatus(Long notificationId, Long userId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(
                        () -> new NotificationNotFoundException(notificationId)
                );

        User user = userRepository.findById(userId)
                .orElseThrow(
                        () -> new UserNotFoundException(userId)
                );

        if (!notificationReadStatusRepository.existsByNotification_IdAndUser_Id(
                notification.getId(),
                user.getId()
        )) {
            NotificationReadStatus notificationReadStatus =
                    new NotificationReadStatus();
            notificationReadStatus.setNotification(notification);
            notificationReadStatus.setUser(user);
            notificationReadStatus.setStatus(ReadStatus.UNREAD);

            return notificationReadStatusRepository.save(notificationReadStatus);
        } else {
            return notificationReadStatusRepository
                    .findByNotification_IdAndUser_Id(notificationId, userId);
        }
    }

}
