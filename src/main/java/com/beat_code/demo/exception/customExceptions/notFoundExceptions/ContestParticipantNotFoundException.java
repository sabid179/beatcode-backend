package com.beat_code.demo.exception.customExceptions.notFoundExceptions;

import lombok.Getter;

@Getter
public class ContestParticipantNotFoundException extends RuntimeException {

    private final Long contestParticipantId;

    public ContestParticipantNotFoundException(Long contestParticipantId) {
        super("Contest participant not found with id: " + contestParticipantId);
        this.contestParticipantId = contestParticipantId;
    }
}