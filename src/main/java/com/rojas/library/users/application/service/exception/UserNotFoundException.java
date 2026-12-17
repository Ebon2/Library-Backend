package com.rojas.library.users.application.service.exception;

import java.util.UUID;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(UUID id) {
        super("USER WITH ID [" + id + "] NOT FOUND");
    }
    public UserNotFoundException(String username) {
        super("USER WITH NAME [" + username + "] NOT FOUND");
    }
}
