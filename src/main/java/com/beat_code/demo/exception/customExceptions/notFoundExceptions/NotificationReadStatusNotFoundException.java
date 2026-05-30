package com.beat_code.demo.exception.customExceptions.notFoundExceptions;

import lombok.Getter;

@Getter
public class NotificationReadStatusNotFoundException extends RuntimeException {

    private final Long notificationId;

    public NotificationReadStatusNotFoundException(Long notificationId) {
        super("Notification read status not found for Notification with id: " + notificationId);
        this.notificationId = notificationId;
    }
}
