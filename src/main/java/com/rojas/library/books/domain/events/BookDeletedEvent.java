package com.rojas.library.books.domain.events;

import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record BookDeletedEvent(
    @Nullable UUID actorId,
    String actorUsername,

    UUID bookId,

    Instant timestamp
) implements BookEvents {

    @Override
    public String action() {
        return "BOOK_DELETED";
    }

    @Override
    public Map<String, Object> details() {
        return Map.of("bookId", bookId);
    }
}
