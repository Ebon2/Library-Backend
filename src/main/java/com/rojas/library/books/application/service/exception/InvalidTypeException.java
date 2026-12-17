package com.rojas.library.books.application.service.exception;

import com.rojas.library.shared.exceptions.DomainConflictException;

public class InvalidTypeException extends DomainConflictException {
    public InvalidTypeException(String type) {
        super("ERROR TYPE: " + type + " NOT ALLOWED");
    }
}
