package com.rojas.library.sales.infrastructure.adapter;

import com.rojas.library.sales.application.port.out.PayRoll;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Component
public class PayRollAdapter implements PayRoll {

    private final ConcurrentMap<UUID, PayResult> transactions = new ConcurrentHashMap<>();

    @Override
    public PayResult pay(
            UUID idempotencyKey,
            UUID saleId,
            UUID customerId,
            String paymentMethodId,
            BigDecimal amount,
            Currency currency
    ) {
        String txId = "tx_" + UUID.randomUUID().toString().substring(0, 8);
        PayResult inProgress = new PayResult(
                PaymentStatus.PENDING,
                txId,
                Instant.now(),
                null,
                "THE PAYMENT IS PROCESSING"
        );

        PayResult existing = transactions.putIfAbsent(idempotencyKey, inProgress);
        if (existing != null) {
            return existing;
        }

        try {
            Thread.sleep(5_000);

            PayResult finalResult = evaluateMockRules(txId, paymentMethodId, amount);

            transactions.put(idempotencyKey, finalResult);
            return finalResult;

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            PayResult interrupted = new PayResult(
                    PaymentStatus.FAILED,
                    txId,
                    Instant.now(),
                    "INTERRUPTED",
                    "THE PAYMENT WAS INTERRUPTED"
            );
            transactions.put(idempotencyKey, interrupted);
            return interrupted;
        }
    }

    private PayResult evaluateMockRules(String txId, String paymentMethodId, BigDecimal amount) {
        if ("pm_declined".equalsIgnoreCase(paymentMethodId)) {
            return new PayResult(
                    PaymentStatus.FAILED,
                    txId,
                    Instant.now(),
                    "INSUFFICIENT_FUNDS",
                    "La tarjeta fue rechazada por fondos insuficientes"
            );
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return new PayResult(
                    PaymentStatus.FAILED,
                    txId,
                    Instant.now(),
                    "INVALID_AMOUNT",
                    "El monto debe ser mayor a cero"
            );
        }

        return new PayResult(
                PaymentStatus.SUCCESS,
                txId,
                Instant.now(),
                null,
                null
        );
    }
}