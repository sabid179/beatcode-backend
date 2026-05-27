package com.beat_code.demo.exception.customExceptions.notFoundExceptions;

import lombok.Getter;

@Getter
public class ProblemNotFoundException extends RuntimeException {

    private final Long problemId;

    public ProblemNotFoundException(Long problemId) {
        super("Problem not found with id: " + problemId);
        this.problemId = problemId;
    }
}
