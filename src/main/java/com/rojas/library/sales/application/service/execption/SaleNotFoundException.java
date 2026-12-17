package com.rojas.library.sales.application.service.execption;

import java.util.UUID;

public class SaleNotFoundException extends RuntimeException {
    public SaleNotFoundException(UUID saleId) {
        super("Sale with ID " + saleId + " not found");
    }
}
