package com.rojas.library.sales.application.service.execption;

import lombok.NonNull;

import java.util.UUID;

public class ActualUserIsNotTheOwnerException extends RuntimeException {
    public ActualUserIsNotTheOwnerException(@NonNull UUID id, UUID currentUserId) {
        super("User with id " + id + " is not the owner of the sale " + currentUserId);
    }
}
