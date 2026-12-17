package com.rojas.library.shared.exceptions;

import java.util.UUID;

public abstract class PrankException extends RuntimeException {
    public PrankException(String message) {
        super(message);
    }

    public abstract UUID getAuthorId();
}
