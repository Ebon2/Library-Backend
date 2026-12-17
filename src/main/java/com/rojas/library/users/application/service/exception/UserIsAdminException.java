package com.rojas.library.users.application.service.exception;

import com.rojas.library.shared.exceptions.DomainConflictException;

import java.util.UUID;

public class UserIsAdminException extends DomainConflictException {
    public UserIsAdminException(UUID id) {
        super("USER WITH ID [" + id + "] IS ALREADY ADMIN");
    }
}
