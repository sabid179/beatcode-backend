package com.beat_code.demo.exception.customExceptions.notFoundExceptions;

import lombok.Getter;

@Getter
public class MassAccountCreationRequestNotFoundException extends RuntimeException {

    private final Long massAccountCreationRequestId;

    public MassAccountCreationRequestNotFoundException(Long massAccountCreationRequestId) {
        super("Mass account creation request not found with id: " + massAccountCreationRequestId);
        this.massAccountCreationRequestId = massAccountCreationRequestId;
    }
}
