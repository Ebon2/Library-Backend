package com.rojas.library.loans.application.service.exceptions;

import java.util.UUID;

public class LoanAlreadyReturnedException extends RuntimeException {
    public LoanAlreadyReturnedException(UUID id) {
        super("LOAN WITH ID " + id + " ALREADY RETURNED");
    }
}
