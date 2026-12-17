package com.rojas.library.sales.domain.cart;

import java.math.BigDecimal;
import java.util.Set;
import java.util.UUID;

public record Cart(
    UUID userId,
    Set<CartItem> items
) {
    public BigDecimal getTotalPrice() {
        return items
                .stream()
                .map(CartItem::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
