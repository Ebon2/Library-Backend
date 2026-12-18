package com.rojas.library.sales.application.service.execption;


import java.util.UUID;

public class ActualUserIsNotTheOwnerException extends RuntimeException {
    public ActualUserIsNotTheOwnerException(UUID id, UUID currentUserId) {
        super("User with id " + id + " is not the owner of the sale " + currentUserId);
    }
}
