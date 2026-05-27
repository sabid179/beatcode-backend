package com.beat_code.demo.exception.customExceptions.notFoundExceptions;

import lombok.Getter;

@Getter
public class ProfileNotFoundException extends RuntimeException {

    private final Long profileId;

    public ProfileNotFoundException(Long profileId) {
        super("Profile not found with id: " + profileId);
        this.profileId = profileId;
    }
}
