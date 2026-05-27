package com.beat_code.demo.exception.customExceptions.alreadyExistsExceptions;

import lombok.Getter;

@Getter
public class ContestProblemAlreadyExistsException extends RuntimeException {

    private final Long contestId;
    private final Long problemId;

    public ContestProblemAlreadyExistsException(Long contestId, Long problemId) {
        super("Problem with id: " + problemId + " already exists in contest with id: " + contestId);
        this.contestId = contestId;
        this.problemId = problemId;
    }
}
