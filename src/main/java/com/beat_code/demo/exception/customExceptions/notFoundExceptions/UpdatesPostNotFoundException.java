package com.beat_code.demo.exception.customExceptions.notFoundExceptions;

import lombok.Getter;

@Getter
public class UpdatesPostNotFoundException extends RuntimeException {

    private final Long updatesPostId;

    public UpdatesPostNotFoundException(Long updatesPostId) {
        super("Updates post not found with id: " + updatesPostId);
        this.updatesPostId = updatesPostId;
    }
}
