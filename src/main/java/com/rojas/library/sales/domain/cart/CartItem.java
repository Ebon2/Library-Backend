package com.rojas.library.sales.domain.cart;

import java.math.BigDecimal;
import java.util.UUID;

public record CartItem(
        UUID itemId,
        String itemName,
        BigDecimal price,
        int quantity
) {
    public BigDecimal getTotal() {
        return  price.multiply(BigDecimal.valueOf(quantity));
    }
}
