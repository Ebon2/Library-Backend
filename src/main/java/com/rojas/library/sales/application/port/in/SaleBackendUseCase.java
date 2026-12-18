package com.rojas.library.sales.application.port.in;


import java.math.BigDecimal;
import java.util.Currency;
import java.util.UUID;

public interface SaleBackendUseCase {
    void handlePayment(
            UUID uuid,
            UUID id,
            UUID uuid1,
            String s,
            BigDecimal total,
            Currency currency
    );
}
