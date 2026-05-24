package com.beat_code.demo.exception.customExceptions;

import lombok.Getter;

@Getter
public class CollaboratorNotFoundException extends RuntimeException {

    private final Long collaboratorId;

    public CollaboratorNotFoundException(Long collaboratorId) {
        super("Collaborator not found with id: " + collaboratorId);
        this.collaboratorId = collaboratorId;
    }
}
