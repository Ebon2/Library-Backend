package com.rojas.library.sales.application.port.out;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;
import java.util.UUID;

@FunctionalInterface
public interface PayRoll {

    PayResult pay(
            UUID idempotencyKey,
            UUID saleId,
            UUID customerId,
            String paymentMethodId,
            BigDecimal amount,
            Currency currency
    );

    record PayResult(
            PaymentStatus status,
            String externalTransactionId,
            Instant processedAt,
            String failureCode,
            String failureMessage
    ) {
        public boolean isSuccess() {
            return status == PaymentStatus.SUCCESS;
        }
    }

    enum PaymentStatus {
        SUCCESS, PENDING, FAILED
    }
}
