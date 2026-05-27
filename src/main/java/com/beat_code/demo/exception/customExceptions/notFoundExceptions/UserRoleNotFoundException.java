package com.beat_code.demo.exception.customExceptions.notFoundExceptions;

import lombok.Getter;

@Getter
public class UserRoleNotFoundException extends RuntimeException {

    private final Long userRoleId;

    public UserRoleNotFoundException(Long userRoleId) {
        super("User role not found with id: " + userRoleId);
        this.userRoleId = userRoleId;
    }
}
