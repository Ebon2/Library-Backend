package com.rojas.library.shopping.application.service.exception;

import java.util.UUID;

public class CartNotFoundException extends RuntimeException {
    public CartNotFoundException(UUID currentUserId) {
        super("Cart not found for userId: " + currentUserId);
    }
}
