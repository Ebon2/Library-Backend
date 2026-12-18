package com.rojas.library.sales.domain.events;

import org.jspecify.annotations.Nullable;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;
import java.util.Map;
import java.util.UUID;

public record SalePaidSuccessEvent(
        @Nullable UUID actorId,
        String actorUsername,
        UUID saleId,
        String externalTransactionId,
        BigDecimal total,
        Currency currency,
        Instant timestamp
) implements SaleEvents {

    @Override
    public String action() {
        return "SALE_PAID_SUCCESS";
    }

    @Override
    public Map<String, Object> details() {
        return Map.of(
                "saleId", saleId,
                "transactionId", externalTransactionId,
                "total", total,
                "currency", currency.getCurrencyCode()
        );
    }
}