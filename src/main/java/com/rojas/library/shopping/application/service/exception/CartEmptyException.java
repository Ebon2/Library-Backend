package com.rojas.library.shopping.application.service.exception;

import java.util.UUID;

public class CartEmptyException extends RuntimeException {
    public CartEmptyException(UUID currentUserId) {
        super("Cart of the user [" +  currentUserId + "] is empty");
    }
}
