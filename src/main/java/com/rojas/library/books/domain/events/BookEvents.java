package com.rojas.library.books.domain.events;

import com.rojas.library.shared.event.AuditEvent;
import lombok.NonNull;
import org.springframework.modulith.NamedInterface;

import java.time.Instant;
import java.util.*;

@NamedInterface("events")
public sealed interface BookEvents extends AuditEvent
        permits BookCreatedEvent, BookDeletedEvent, BookUpdatedEvent {

    static BookDeletedEvent deleteEvent(
            UUID actorId,
            String actorUsername,
            @NonNull UUID bookId
    ){
        return new BookDeletedEvent(
                actorId,
                actorUsername,
                bookId,
                Instant.now()
        );
    }

    static BookUpdatedEvent updateEvent(
            UUID actorId,
            String actorUsername,
            @NonNull UUID bookId,
            @NonNull String bookType,
            @NonNull Map<String, Object> details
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
            UUID actorId,
            String actorUsername,
            @NonNull UUID bookId,
            @NonNull String bookTitle,
            @NonNull String type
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