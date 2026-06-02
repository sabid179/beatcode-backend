package com.beat_code.demo.exception.customExceptions.notFoundExceptions;

import lombok.*;

@Getter
public class UserNotFoundException extends RuntimeException {

    private final Long userId;
    private final String handle;
    private final String email;

    public UserNotFoundException(Long userId) {
        super("User not found with id: " + userId);
        this.userId = userId;
        this.handle = null;
        this.email = null;
    }

    public UserNotFoundException(String handle) {
        super("User not found with handle: " + handle);
        this.handle = handle;
        this.userId = null;
        this.email = null;
    }

    public UserNotFoundException(String email, boolean byMail) {
        super("User not found with email address: " + email);

        if (byMail) {
            this.email = email;
        } else {
            this.email = null;
        }

        this.handle = null;
        this.userId = null;
    }
}
