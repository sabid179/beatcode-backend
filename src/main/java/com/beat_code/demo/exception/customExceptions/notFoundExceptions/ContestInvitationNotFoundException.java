package com.beat_code.demo.exception.customExceptions.notFoundExceptions;

import lombok.Getter;

@Getter
public class ContestInvitationNotFoundException extends RuntimeException {

    private final Long contestInvitationId;

    public ContestInvitationNotFoundException(Long contestInvitationId) {
        super("Contest invitation not found with id: " + contestInvitationId);
        this.contestInvitationId = contestInvitationId;
    }
}
