package com.rojas.library.shopping.application.service.exception;

import java.util.UUID;

public class UserHasShoppingCartAlreadyException extends RuntimeException {
    public UserHasShoppingCartAlreadyException(UUID userId) {
        super("User with id [" + userId + "] has shopping cart already");
    }
}
