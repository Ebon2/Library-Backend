package com.rojas.library.sales.domain.events;

import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record SalePaidDeclinedEvent(
        @Nullable UUID actorId,
        String actorUsername,
        UUID saleId,
        String failureCode,
        String reason,
        Instant timestamp
) implements SaleEvents {

    @Override
    public String action() {
        return "SALE_PAID_DECLINED";
    }

    @Override
    public Map<String, Object> details() {
        return Map.of(
                "saleId", saleId,
                "failureCode", failureCode != null ? failureCode : "UNKNOWN",
                "reason", reason != null ? reason : "Payment declined"
        );
    }
}