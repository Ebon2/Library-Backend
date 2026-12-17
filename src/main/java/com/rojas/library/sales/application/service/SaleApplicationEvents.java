package com.rojas.library.sales.application.service;

import lombok.NonNull;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.UUID;

public sealed interface SaleApplicationEvents {
    record ProcessPaymentCommandEvent(
            UUID idempotencyKey,
            @NonNull UUID id,
            UUID userId,
            String paymentMethodId,
            @NonNull BigDecimal total,
            @NonNull Currency currency
    ) implements SaleApplicationEvents { }
}
