package com.rojas.library.loans.application.service.exceptions;

import java.util.UUID;

public class BookWithoutUnitesException extends RuntimeException {
    public BookWithoutUnitesException(UUID bookId) {
        super("THE BOOK WITH ID [" +  bookId + "] HAS NO ENTITIES AVAILABLE");
    }
}
