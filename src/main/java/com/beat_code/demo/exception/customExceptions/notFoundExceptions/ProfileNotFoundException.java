package com.beat_code.demo.exception.customExceptions.notFoundExceptions;

import lombok.Getter;

@Getter
public class ProfileNotFoundException extends RuntimeException {

    private final Long userId;

    public ProfileNotFoundException(Long userId) {
        super("Profile not found with userId: " + userId);
        this.userId = userId;
    }
}
