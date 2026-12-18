package com.rojas.library.users.domain.events;

import com.rojas.library.shared.event.AuditEvent;
import org.springframework.modulith.NamedInterface;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@NamedInterface("events")
public sealed interface UserEvents extends AuditEvent permits UserCreatedEvent, UserUpdatedEvent {

    static UserEvents updateEvent(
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

    static UserEvents createEvent(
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
