package com.rojas.library.loans.application.service.exceptions;

import lombok.Getter;

import java.util.UUID;

public class LoanNotFoundException extends RuntimeException {
    public LoanNotFoundException(UUID id) {
        super("LOAN WITH ID [" +  id + "] NOT FOUND");
    }

}
