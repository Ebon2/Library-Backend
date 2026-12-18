package com.rojas.library.shopping.domain.events;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record CartCreatedEvent(
    UUID userId,
    Instant timestamp

) implements  ShoppingCartEvents {

    @Override
    public UUID actorId() {
        return null;
    }

    @Override
    public String actorUsername() {
        return "SYSTEM";
    }

    @Override
    public String action() {
        return "CART_CREATED";
    }

    @Override
    public Map<String, Object> details() {
        return Map.of("userId", this.userId);
    }
}