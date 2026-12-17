package com.rojas.library.shopping.domain;

import com.rojas.library.shared.event.AuditEvent;
import org.springframework.modulith.NamedInterface;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@NamedInterface("events")
public sealed interface ShoppingCartEvents extends AuditEvent {
    record CartCreatedEvent(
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
    record CartItemAddedEvent(
            UUID actorId,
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
    record CartUpdatedQuantity(
            UUID actorId,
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

    record CartItemsRemovedEvent(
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

    static CartCreatedEvent createdEvent(UUID userId) {
        return new CartCreatedEvent(userId, Instant.now());
    }

    static CartItemAddedEvent CartItemAddedEvent(
            UUID actorId,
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

    static CartUpdatedQuantity updatedQuantity(
            UUID actorId,
            String actorUsername,
            Map<UUID, Integer> items
    ) {
        return new CartUpdatedQuantity(actorId, actorUsername, items, Instant.now());
    }

    static CartItemsRemovedEvent itemsRemovedEvent(
            UUID actorId,
            String actorUsername,
            List<UUID> items
    ) {
        return new CartItemsRemovedEvent(actorId, actorUsername, items, Instant.now());
    }
}
