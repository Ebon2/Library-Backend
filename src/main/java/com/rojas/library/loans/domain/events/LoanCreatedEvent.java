package com.rojas.library.loans.domain.events;

import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record LoanCreatedEvent(
        UUID loanId,
        @Nullable UUID actorId,
        String actorUsername,
        UUID bookId,
        Instant timestamp
) implements LoanEvents {
    @Override
    public String action() {
        return "LOAN_CREATED";
    }

    @Override
    public Map<String, Object> details() {
        return Map.of(
                "bookId", bookId,
                "userId", actorId,
                "loanId", loanId
        );
    }
}
