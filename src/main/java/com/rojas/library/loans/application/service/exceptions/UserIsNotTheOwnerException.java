package com.rojas.library.loans.application.service.exceptions;

import java.util.UUID;

public class UserIsNotTheOwnerException extends RuntimeException {
    public UserIsNotTheOwnerException(UUID userId, UUID loanId) {
        super("USER WITH ID [" + userId + "] IS NOT THE OWNER OF THE LOAN WITH ID [" + loanId + "]");
    }
}
