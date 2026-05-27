package com.beat_code.demo.exception.customExceptions.notFoundExceptions;

import lombok.Getter;

@Getter
public class NotificationReadStatusNotFoundException extends RuntimeException {

    private final Long notificationReadStatusId;

    public NotificationReadStatusNotFoundException(Long notificationReadStatusId) {
        super("Notification read status not found with id: " + notificationReadStatusId);
        this.notificationReadStatusId = notificationReadStatusId;
    }
}
