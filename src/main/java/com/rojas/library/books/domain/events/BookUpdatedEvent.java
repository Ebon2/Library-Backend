package com.rojas.library.books.domain.events;

import java.time.Instant;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public record BookUpdatedEvent(
            UUID actorId,
            String actorUsername,
            UUID bookId,
            String type,
            Instant timestamp,
            Map<String, Object> details
    ) implements BookEvents {

        @Override
        public String action() {
            return "BOOK_UPDATED";
        }

        @Override
        public Map<String, Object> details() {
            var d = new HashMap<>(details);
            d.put("bookId", bookId);
            d.put("bookType", type);
            return Collections.unmodifiableMap(d);
        }
    }
