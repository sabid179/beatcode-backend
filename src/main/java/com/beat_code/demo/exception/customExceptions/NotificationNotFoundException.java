package com.beat_code.demo.exception.customExceptions;

import lombok.Getter;

@Getter
public class NotificationNotFoundException extends RuntimeException {

    private final Long notificationId;

    public NotificationNotFoundException(Long notificationId) {
        super("Notification not found with id: " + notificationId);
        this.notificationId = notificationId;
    }
}
