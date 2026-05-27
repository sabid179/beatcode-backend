package com.beat_code.demo.exception.customExceptions.notFoundExceptions;

import lombok.Getter;

@Getter
public class ContestApprovalRequestNotFoundException extends RuntimeException {

    private final Long contestApprovalRequestId;

    public ContestApprovalRequestNotFoundException(Long contestApprovalRequestId) {
        super("Contest approval request not found with id: " + contestApprovalRequestId);
        this.contestApprovalRequestId = contestApprovalRequestId;
    }
}
