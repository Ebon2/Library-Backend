package com.rojas.library.users.domain.events;

import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record UserUpdatedEvent(
        @Nullable UUID actorId,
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
