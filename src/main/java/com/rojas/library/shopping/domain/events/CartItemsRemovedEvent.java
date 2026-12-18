package com.rojas.library.shopping.domain.events;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public record CartItemsRemovedEvent(
        UUID actorId,
        String actorUsername,
        List<UUID> itemIds,
        Instant timestamp
) implements ShoppingCartEvents {
    @Override
    public String action() {
        return "CART_ITEMS_REMOVED";
    }

    @Override
    public Map<String, Object> details() {
        return Map.of("items", itemIds);
    }
    }