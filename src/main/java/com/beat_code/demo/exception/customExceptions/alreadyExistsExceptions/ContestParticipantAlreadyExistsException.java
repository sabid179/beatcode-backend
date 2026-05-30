package com.beat_code.demo.exception.customExceptions.alreadyExistsExceptions;

import lombok.Getter;

@Getter
public class ContestParticipantAlreadyExistsException extends RuntimeException {

    private final Long contestId;
    private final Long participantId;

    public ContestParticipantAlreadyExistsException(Long contestId, Long participantId) {
        super("User with id: " + participantId + " is already a participant in contest with id: " + contestId);
        this.contestId = contestId;
        this.participantId = participantId;
    }
}
