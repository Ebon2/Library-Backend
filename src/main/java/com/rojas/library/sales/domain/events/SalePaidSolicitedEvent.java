package com.rojas.library.sales.domain.events;

import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.Nullable;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;
import java.util.Map;
import java.util.UUID;

public record SalePaidSolicitedEvent(
        @Nullable UUID actorId,
        String actorUsername,
        UUID saleId,
        BigDecimal total,
        Currency currency,
        Instant timestamp
) implements SaleEvents {

    @Override
    @Contract(pure = true)
    public String action() {
        return "SALE_PAID_SOLICITED";
    }

    @Override
    public Map<String, Object> details() {
        return Map.of(
                "saleId", saleId,
                "total", total,
                "currency", currency.getCurrencyCode()
        );
    }
}