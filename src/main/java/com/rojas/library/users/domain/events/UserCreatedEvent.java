package com.rojas.library.users.domain.events;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record UserCreatedEvent(
            UUID userId,
            String username,
            Instant timestamp
    ) implements UserEvents {
        @Override
        public UUID actorId() {
            return userId;
        }

        @Override
        public String actorUsername() {
            return username;
        }

        @Override
        public String action() {
            return "USER_CREATED";
        }

        @Override
        public Map<String, Object> details() {
            return Map.of();
        }
    }