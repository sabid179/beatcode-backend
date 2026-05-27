package com.beat_code.demo.exception.customExceptions.notFoundExceptions;

import lombok.Getter;

@Getter
public class SubmissionNotFoundException extends RuntimeException {

    private final Long submissionId;

    public SubmissionNotFoundException(Long submissionId) {
        super("Submission not found with id: " + submissionId);
        this.submissionId = submissionId;
    }
}
