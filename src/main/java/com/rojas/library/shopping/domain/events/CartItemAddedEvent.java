package com.rojas.library.shopping.domain.events;

import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record CartItemAddedEvent(
        @Nullable UUID actorId,
        String actorUsername,
        UUID item,
        int quantity,
        Instant timestamp
) implements ShoppingCartEvents {
    @Override
    public String action() {
        return "CART_ITEM_ADDED";
    }

    @Override
    public Map<String, Object> details() {
        return Map.of(
                "itemId", item,
                "quantity", quantity
        );
    }
}