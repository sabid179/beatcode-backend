package com.beat_code.demo.exception.customExceptions.alreadyExistsExceptions;

import lombok.Getter;

@Getter
public class ContestInvitationAlreadyExistsException extends RuntimeException {

    private final Long contestId;
    private final Long userId;

    public ContestInvitationAlreadyExistsException(Long contestId, Long userId) {
        super("User with id: " + userId + " is already invited to contest with id: " + contestId);
        this.contestId = contestId;
        this.userId = userId;
    }
}
