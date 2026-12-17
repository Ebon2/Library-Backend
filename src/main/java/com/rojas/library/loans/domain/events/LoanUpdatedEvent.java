package com.rojas.library.loans.domain.events;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record LoanUpdatedEvent(
            UUID loanId,
            UUID actorId,
            String actorUsername,
            Instant timestamp,

            Map<String, Object> details
    ) implements LoanEvents {
        @Override
        public String action() {
            return "LOAN_UPDATED";
        }
    }