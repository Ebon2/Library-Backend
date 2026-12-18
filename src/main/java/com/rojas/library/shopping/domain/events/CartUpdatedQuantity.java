package com.rojas.library.shopping.domain.events;

import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record CartUpdatedQuantity(
        @Nullable UUID actorId,
        String actorUsername,
        Map<UUID, Integer> itemsUpdated,

        Instant timestamp
) implements ShoppingCartEvents {
    @Override
    public String action() {
        return "CART_ITEM_UPDATED";
    }

    @Override
    public Map<String, Object> details() {
        return Map.of("items", itemsUpdated);
    }
}