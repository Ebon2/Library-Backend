package com.rojas.library.books.domain.events;

import com.rojas.library.shared.event.AuditEvent;
import lombok.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.modulith.NamedInterface;

import java.time.Instant;
import java.util.*;

@NamedInterface("events")
public sealed interface BookEvents extends AuditEvent
        permits BookCreatedEvent, BookDeletedEvent, BookUpdatedEvent {

    static BookDeletedEvent deleteEvent(
            @Nullable UUID actorId,
            String actorUsername,
            UUID bookId
    ){
        return new BookDeletedEvent(
                actorId,
                actorUsername,
                bookId,
                Instant.now()
        );
    }

    static BookUpdatedEvent updateEvent(
            @Nullable UUID actorId,
            String actorUsername,
            UUID bookId,
            String bookType,
            Map<String, Object> details
    ){
        return new BookUpdatedEvent(
                actorId,
                actorUsername,
                bookId,
                bookType,
                Instant.now(),
                details
        );
    }

    static BookCreatedEvent createEvent(
            @Nullable UUID actorId,
            String actorUsername,
            UUID bookId,
            String bookTitle,
            String type
    ) {
        return new BookCreatedEvent(
                actorId,
                actorUsername,
                bookId,
                bookTitle,
                type,
                Instant.now()
        );
    }
}