package com.rojas.library.users.application.service.exception;

import com.rojas.library.shared.exceptions.DomainConflictException;

import java.util.UUID;

public class UserIsNotAdminException extends DomainConflictException {
    public UserIsNotAdminException(UUID id) {
        super("USER WITH ID [" + id + "] IS NOT ADMIN");
    }
}
