package com.rojas.library.loans.domain.events;

import com.rojas.library.shared.event.AuditEvent;
import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public sealed interface LoanEvents extends AuditEvent
        permits LoanCreatedEvent, LoanDeletedEvent, LoanReturnedEvent, LoanUpdatedEvent {
    static LoanEvents createEvent(
            UUID loanId,
            @Nullable UUID actorId,
            String actorUsername,
            UUID bookId
    ) {
        return new LoanCreatedEvent(
                loanId,
                actorId,
                actorUsername,
                bookId,
                Instant.now()
        );
    }

    static LoanEvents deleteEvent(
            UUID loanId,
            @Nullable UUID actorId,
            String actorUsername
    ) {
        return new LoanDeletedEvent(
                loanId,
                actorId,
                actorUsername,
                Instant.now()
        );
    }

    static LoanEvents returnedEvent(
            UUID loanId,
            @Nullable UUID actorId,
            UUID bookId,
            String actorUsername
    ) {
        return new LoanReturnedEvent(
                loanId,
                actorId,
                bookId,
                actorUsername,
                Instant.now()
        );
    }

    static LoanEvents updateEvent(
            UUID loanId,
            UUID actorId,
            String actorUsername,
            Map<String, Object> details
    ) {
        return new  LoanUpdatedEvent(
                loanId,
                actorId,
                actorUsername,
                Instant.now(),
                details
        );
    }
}
