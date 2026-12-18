package com.rojas.library.sales.domain.events;

import com.rojas.library.shared.event.AuditEvent;
import org.jspecify.annotations.Nullable;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;
import java.util.UUID;

public sealed interface SaleEvents extends AuditEvent
        permits SalePaidDeclinedEvent, SalePaidSolicitedEvent, SalePaidSuccessEvent {

    static SalePaidSolicitedEvent paidSolicited(
            @Nullable UUID actorId,
            String actorUsername,
            UUID saleId,
            BigDecimal total,
            Currency currency
    ) {
        return new SalePaidSolicitedEvent(
                actorId,
                actorUsername,
                saleId,
                total,
                currency,
                Instant.now()
        );
    }

    static SalePaidSuccessEvent paidSuccess(
            @Nullable UUID actorId,
            String actorUsername,
            UUID saleId,
            String externalTransactionId,
            BigDecimal total,
            Currency currency
    ) {
        return new SalePaidSuccessEvent(
                actorId,
                actorUsername,
                saleId,
                externalTransactionId,
                total,
                currency,
                Instant.now()
        );
    }

    static SalePaidDeclinedEvent paidDeclined(
            @Nullable UUID actorId,
            String actorUsername,
            UUID saleId,
            String failureCode,
            String reason
    ) {
        return new SalePaidDeclinedEvent(
                actorId,
                actorUsername,
                saleId,
                failureCode,
                reason,
                Instant.now()
        );
    }
}