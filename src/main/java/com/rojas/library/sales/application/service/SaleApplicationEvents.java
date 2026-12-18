package com.rojas.library.sales.application.service;


import java.math.BigDecimal;
import java.util.Currency;
import java.util.UUID;

public sealed interface SaleApplicationEvents {
    record ProcessPaymentCommandEvent(
            UUID idempotencyKey,
            UUID id,
            UUID userId,
            String paymentMethodId,
            BigDecimal total,
            Currency currency
    ) implements SaleApplicationEvents { }
}
