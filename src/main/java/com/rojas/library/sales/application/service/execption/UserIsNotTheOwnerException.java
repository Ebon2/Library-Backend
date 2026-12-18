package com.rojas.library.sales.application.service.execption;

import java.util.UUID;

public class UserIsNotTheOwnerException extends RuntimeException {
    public UserIsNotTheOwnerException(UUID userId, UUID saleId) {
        super("USER WITH ID [" + userId + "] IS NOT THE OWNER OF THE SALE WITH ID [" + saleId + "]");
    }
}
