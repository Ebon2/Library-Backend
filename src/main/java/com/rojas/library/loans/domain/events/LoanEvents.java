package com.rojas.library.loans.domain.events;

import com.rojas.library.shared.event.AuditEvent;
import lombok.NonNull;
import org.springframework.modulith.NamedInterface;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public sealed interface LoanEvents extends AuditEvent
        permits LoanCreatedEvent, LoanDeletedEvent, LoanReturnedEvent, LoanUpdatedEvent
{}
