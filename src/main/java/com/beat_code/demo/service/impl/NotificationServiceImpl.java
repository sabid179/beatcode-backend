package com.beat_code.demo.service.impl;

import com.beat_code.demo.dto.notificationDTOs.NotificationRequestDto;
import com.beat_code.demo.dto.notificationDTOs.NotificationResponseDto;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ContestNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.NotificationNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.UserNotFoundException;
import com.beat_code.demo.model.Contest;
import com.beat_code.demo.model.Notification;
import com.beat_code.demo.model.User;
import com.beat_code.demo.repository.*;
import com.beat_code.demo.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;
    private final ContestRepository contestRepository;
    private final ContestParticipantRepository contestParticipantRepository;
    private final ContestProblemRepository contestProblemRepository;

    @Override
    public NotificationResponseDto createNotification(NotificationRequestDto notificationRequestDto) {
        Notification notification = new Notification();
        applyNotificationFields(notification, notificationRequestDto);

        Notification savedNotification = notificationRepository.save(notification);
        return NotificationResponseDto.fromNotification(savedNotification);
    }

    @Override
    public NotificationResponseDto getNotification(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new NotificationNotFoundException(id));
        return NotificationResponseDto.fromNotification(notification);
    }

    @Override
    public List<NotificationResponseDto> getAllNotifications() {
        return notificationRepository.findAll()
                .stream()
                .map(NotificationResponseDto::fromNotification)
                .toList();
    }

    @Override
    public List<NotificationResponseDto> getAllNotificationsOfAUser(Long userId) {
        userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        // Get all contest IDs where user is involved
        Set<Long> allContestIds = new HashSet<>();

        // 1. User as contest participant
        List<Long> participantContestIds = contestParticipantRepository.findContestIdsByParticipantId(userId);
        allContestIds.addAll(participantContestIds);

        // 2. User as contest host
        List<Long> hostContestIds = contestRepository.findContestIdsByHostId(userId);
        allContestIds.addAll(hostContestIds);

        // 3. User as problem setter (in contests)
        List<Long> setterContestIds = contestProblemRepository.findContestIdsBySetterId(userId);
        allContestIds.addAll(setterContestIds);

        // Get all notifications for the user
        List<Notification> notifications = notificationRepository.findNotificationsForUser(userId, allContestIds);

        // Sort by createdAt descending (newest first)
        notifications.sort((a, b) -> b.getCreatedAt().compareTo(a.getCreatedAt()));

        return notifications.stream()
                .map(NotificationResponseDto::fromNotification)
                .collect(Collectors.toList());
    }

    @Override
    public NotificationResponseDto updateNotification(Long id, NotificationRequestDto notificationRequestDto) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new NotificationNotFoundException(id));

        if (notificationRequestDto.getTargetReceiver() != null) {
            notification.setTargetReceiver(notificationRequestDto.getTargetReceiver());
        }

        if (notificationRequestDto.getUserId() != null) {
            User user = userRepository.findById(notificationRequestDto.getUserId())
                    .orElseThrow(() -> new UserNotFoundException(notificationRequestDto.getUserId()));
            notification.setUser(user);
        }

        if (notificationRequestDto.getContestId() != null) {
            Contest contest = contestRepository.findById(notificationRequestDto.getContestId())
                    .orElseThrow(() -> new ContestNotFoundException(notificationRequestDto.getContestId()));
            notification.setContest(contest);
        }

        if (notificationRequestDto.getSetterId() != null) {
            User setter = userRepository.findById(notificationRequestDto.getSetterId())
                    .orElseThrow(() -> new UserNotFoundException(notificationRequestDto.getSetterId()));
            notification.setSetter(setter);
        }

        if (notificationRequestDto.getNotificationType() != null) {
            notification.setNotificationType(notificationRequestDto.getNotificationType());
        }

        if (notificationRequestDto.getNotificationTitle() != null) {
            notification.setNotificationTitle(notificationRequestDto.getNotificationTitle());
        }

        if (notificationRequestDto.getNotificationBody() != null) {
            notification.setNotificationBody(notificationRequestDto.getNotificationBody());
        }

        if (notificationRequestDto.getActionUrl() != null) {
            notification.setActionUrl(notificationRequestDto.getActionUrl());
        }

        Notification updatedNotification = notificationRepository.save(notification);
        return NotificationResponseDto.fromNotification(updatedNotification);
    }

    @Override
    public void deleteNotification(Long id) {
        if (!notificationRepository.existsById(id)) {
            throw new NotificationNotFoundException(id);
        }
        notificationRepository.deleteById(id);
    }

    private void applyNotificationFields(Notification notification, NotificationRequestDto notificationRequestDto) {
        notification.setTargetReceiver(notificationRequestDto.getTargetReceiver());

        if (notificationRequestDto.getUserId() != null) {
            notification.setUser(userRepository.findById(notificationRequestDto.getUserId())
                    .orElseThrow(() -> new UserNotFoundException(notificationRequestDto.getUserId())));
        }

        if (notificationRequestDto.getContestId() != null) {
            notification.setContest(contestRepository.findById(notificationRequestDto.getContestId())
                    .orElseThrow(() -> new ContestNotFoundException(notificationRequestDto.getContestId())));
        }

        if (notificationRequestDto.getSetterId() != null) {
            notification.setSetter(userRepository.findById(notificationRequestDto.getSetterId())
                    .orElseThrow(() -> new UserNotFoundException(notificationRequestDto.getSetterId())));
        }

        notification.setNotificationType(notificationRequestDto.getNotificationType());
        notification.setNotificationTitle(notificationRequestDto.getNotificationTitle());
        notification.setNotificationBody(notificationRequestDto.getNotificationBody());
        notification.setActionUrl(notificationRequestDto.getActionUrl());
    }
}
