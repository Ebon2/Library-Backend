package com.rojas.library.sales.domain;

import com.rojas.library.sales.domain.cart.Cart;
import com.rojas.library.sales.domain.cart.CartItem;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;
import java.util.Set;
import java.util.UUID;

public final class Sale {
    private final UUID id;
    private final UUID userId;
    private final Set<CartItem> items;
    private final BigDecimal total;
    private final Currency currency;
    private final Instant timestamp;
    private SaleStatus status;
    private String externalTransactionId;

    public Sale(
            UUID id,
            UUID userId,
            Set<CartItem> items,
            BigDecimal total,
            Currency currency,
            Instant timestamp,
            SaleStatus status,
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
            UUID userId,
            Cart cart,
            Currency currency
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
                "NOT_ID"
        );
    }

    public void markAsPaid(String transactionId) {
        if (this.status == SaleStatus.PAID)
            throw new IllegalStateException("Sale is already paid");

        this.status = SaleStatus.PAID;
        this.externalTransactionId = transactionId;
    }

    public void markAsFailed() {
        this.status = SaleStatus.FAILED;
    }

    public UUID getId() {
        return id;
    }

    public UUID getUserId() {
        return userId;
    }

    public Set<CartItem> getItems() {
        return items;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public Currency getCurrency() {
        return currency;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public SaleStatus getStatus() {
        return status;
    }

    public String getExternalTransactionId() {
        return externalTransactionId;
    }
}