package com.beat_code.demo.exception.customExceptions.notFoundExceptions;

import lombok.Getter;

@Getter
public class ContestClarificationNotFoundException extends RuntimeException {

    private final Long contestClarificationId;

    public ContestClarificationNotFoundException(Long contestClarificationId) {
        super("Contest clarification not found with id: " + contestClarificationId);
        this.contestClarificationId = contestClarificationId;
    }
}
