package com.rojas.library.users.application.service.exception;

import com.rojas.library.shared.exceptions.DomainConflictException;

public class EmailAlreadyExistsException extends DomainConflictException {
    public EmailAlreadyExistsException(String email) {
        super("EMAIL [" +  email + "] ALREADY EXISTS");
    }
}
