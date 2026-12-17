package com.rojas.library.shopping.application.service.exception;

import com.rojas.library.shared.exceptions.ResourceNotFoundException;

import java.util.UUID;

public class BookNotFoundException extends ResourceNotFoundException {
    public BookNotFoundException(String title) {
        super("BOOK WITH TITLE [" +  title + "] NOT FOUND");
    }
    public BookNotFoundException(UUID id) {
        super("BOOK WITH ID [" +  id + "] NOT FOUND");
    }
}
