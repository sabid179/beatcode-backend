package com.beat_code.demo.exception.customExceptions.notFoundExceptions;

import lombok.Getter;

@Getter
public class SnippetNotFoundException extends RuntimeException {

    private final Long snippetId;

    public SnippetNotFoundException(Long snippetId) {
        super("Snippet not found with id: " + snippetId);
        this.snippetId = snippetId;
    }
}
