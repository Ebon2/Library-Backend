package com.rojas.library.users.domain;

import com.rojas.library.shared.event.AuditEvent;
import org.springframework.modulith.NamedInterface;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@NamedInterface("events")
public sealed interface UserEvents extends AuditEvent {
    record UserCreatedEvent(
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

    record UserUpdatedEvent(
            UUID actorId,
            String actorUsername,
            UUID targetId,
            Instant timestamp,
            Map<String, Object> details
    ) implements UserEvents {
        @Override
        public String action() {
            return "USER_UPDATED";
        }
    }

    static UserUpdatedEvent updateEvent(
            UUID actorId,
            String actorUsername,
            UUID targetId,
            Map<String, Object> details
    ) {
        return new UserUpdatedEvent(
                actorId,
                actorUsername,
                targetId,
                Instant.now(),
                details
        );
    }

    static UserCreatedEvent createEvent(
            UUID userId,
            String username
    ) {
        return  new UserCreatedEvent(
                userId,
                username,
                Instant.now()
        );
    }
}
