package com.rojas.library.loans.domain.events;

import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record LoanReturnedEvent(
        UUID loanId,
        @Nullable UUID actorId,
        UUID bookId,
        String actorUsername,
        Instant timestamp
) implements LoanEvents {
    @Override
    public String action() {
        return "LOAN_RETURNED";
    }

    @Override
    public Map<String, Object> details() {
        return Map.of("loanId", loanId);
    }
}