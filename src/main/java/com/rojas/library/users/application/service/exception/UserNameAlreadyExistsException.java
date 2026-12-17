package com.rojas.library.users.application.service.exception;

import com.rojas.library.shared.exceptions.DomainConflictException;

public class UserNameAlreadyExistsException extends DomainConflictException {
    public UserNameAlreadyExistsException(String userName) {
        super("USERNAME [" +  userName + "] ALREADY EXISTS");
    }
}
