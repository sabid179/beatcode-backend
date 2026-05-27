package com.beat_code.demo.exception.customExceptions.notFoundExceptions;

import lombok.Getter;

@Getter
public class TestCaseNotFoundException extends RuntimeException {

    private final Long testCaseId;

    public TestCaseNotFoundException(Long testCaseId) {
        super("Test case not found with id: " + testCaseId);
        this.testCaseId = testCaseId;
    }
}
