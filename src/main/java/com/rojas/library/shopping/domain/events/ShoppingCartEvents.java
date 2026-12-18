package com.rojas.library.shopping.domain.events;

import com.rojas.library.shared.event.AuditEvent;
import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public sealed interface ShoppingCartEvents extends AuditEvent
        permits CartCreatedEvent, CartItemAddedEvent,
        CartItemsRemovedEvent, CartUpdatedQuantity {
    static ShoppingCartEvents createdEvent(UUID userId) {
        return new CartCreatedEvent(userId, Instant.now());
    }

    static ShoppingCartEvents CartItemAddedEvent(
            @Nullable UUID actorId,
            String actorUsername,
            UUID item,
            int quantity
    ) {
        return new CartItemAddedEvent(
                actorId,
                actorUsername,
                item,
                quantity,
                Instant.now()
        );
    }

    static ShoppingCartEvents updatedQuantity(
            @Nullable UUID actorId,
            String actorUsername,
            Map<UUID, Integer> items
    ) {
        return new CartUpdatedQuantity(actorId, actorUsername, items, Instant.now());
    }

    static ShoppingCartEvents itemsRemovedEvent(
            @Nullable UUID actorId,
            String actorUsername,
            List<UUID> items
    ) {
        return new CartItemsRemovedEvent(actorId, actorUsername, items, Instant.now());
    }
}
