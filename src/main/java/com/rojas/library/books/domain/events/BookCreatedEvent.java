package com.rojas.library.books.domain.events;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record BookCreatedEvent(
            UUID actorId,
            String actorUsername,
            UUID bookId,
            String bookTitle,
            String type,
            Instant timestamp
    ) implements BookEvents {

        @Override
        public String action() {
            return "BOOK_CREATED";
        }

        @Override
        public Map<String, Object> details() {
            return Map.of(
                    "bookId", bookId,
                    "bookTitle", bookTitle,
                    "type", type
            );
        }
    }