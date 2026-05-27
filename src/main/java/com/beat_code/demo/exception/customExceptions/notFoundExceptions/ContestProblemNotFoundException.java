package com.beat_code.demo.exception.customExceptions.notFoundExceptions;

import lombok.Getter;

@Getter
public class ContestProblemNotFoundException extends RuntimeException {

    private final Long contestProblemId;

    public ContestProblemNotFoundException(Long contestProblemId) {
        super("Contest problem not found with id: " + contestProblemId);
        this.contestProblemId = contestProblemId;
    }
}
