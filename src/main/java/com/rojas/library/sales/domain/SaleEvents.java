package com.rojas.library.sales.domain;

import com.rojas.library.shared.event.AuditEvent;
import org.jetbrains.annotations.Contract;
import org.springframework.modulith.NamedInterface;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;
import java.util.Map;
import java.util.UUID;

@NamedInterface("events")
public sealed interface SaleEvents extends AuditEvent {

    record SalePaidSolicitedEvent(
            UUID actorId,
            String actorUsername,
            UUID saleId,
            BigDecimal total,
            Currency currency,
            Instant timestamp
    ) implements SaleEvents {

        @Contract(pure = true)
        @Override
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

    record SalePaidSuccessEvent(
            UUID actorId,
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

    record SalePaidDeclinedEvent(
            UUID actorId,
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

    // --- Factory Methods ---

    static SalePaidSolicitedEvent paidSolicited(
            UUID actorId,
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
            UUID actorId,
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
            UUID actorId,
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