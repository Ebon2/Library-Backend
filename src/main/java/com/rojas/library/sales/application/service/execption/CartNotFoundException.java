package com.rojas.library.sales.application.service.execption;

import java.util.UUID;

public class CartNotFoundException extends RuntimeException {
    public CartNotFoundException(UUID currentUserId) {
        super("Cart not found for userId: " + currentUserId);
    }
}
