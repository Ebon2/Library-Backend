package com.rojas.library.shared.event;

import org.springframework.modulith.NamedInterface;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface AuditEvent{
        UUID actorId();
        String actorUsername();
        String action();

        Instant timestamp();
        Map<String, Object> details();
}
