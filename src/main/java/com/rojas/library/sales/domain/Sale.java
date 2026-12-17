package com.rojas.library.sales.domain;

import com.rojas.library.sales.domain.cart.Cart;
import com.rojas.library.sales.domain.cart.CartItem;
import lombok.Getter;
import lombok.NonNull;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;
import java.util.Set;
import java.util.UUID;

@Getter
public final class Sale {
    private final @NonNull UUID id;
    private final @NonNull UUID userId;
    private final @NonNull Set<CartItem> items;
    private final @NonNull BigDecimal total;
    private final @NonNull Currency currency;
    private final @NonNull Instant timestamp;
    private SaleStatus status;
    private String externalTransactionId;

    public Sale(
            @NonNull UUID id,
            @NonNull UUID userId,
            @NonNull Set<CartItem> items,
            @NonNull BigDecimal total,
            @NonNull Currency currency,
            @NonNull Instant timestamp,
            @NonNull SaleStatus status,
            String externalTransactionId
    ) {
        if (items.isEmpty()) {
            throw new IllegalArgumentException("A sale must have at least one item");
        }
        this.id = id;
        this.userId = userId;
        this.items = Set.copyOf(items);
        this.total = total;
        this.currency = currency;
        this.timestamp = timestamp;
        this.status = status;
        this.externalTransactionId = externalTransactionId;
    }

    public static Sale newSell(
            @NonNull UUID userId,
            @NonNull Cart cart,
            @NonNull Currency currency
    ) {
        BigDecimal calculatedTotal = cart.getTotalPrice();

        return new Sale(
                UUID.randomUUID(),
                userId,
                cart.items(),
                calculatedTotal,
                currency,
                Instant.now(),
                SaleStatus.PENDING,
                null
        );
    }

    public void markAsPaid(@NonNull String transactionId) {
        if (this.status == SaleStatus.PAID)
            throw new IllegalStateException("Sale is already paid");

        this.status = SaleStatus.PAID;
        this.externalTransactionId = transactionId;
    }

    public void markAsFailed() {
        this.status = SaleStatus.FAILED;
    }
}