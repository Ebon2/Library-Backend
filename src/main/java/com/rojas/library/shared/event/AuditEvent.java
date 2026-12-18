package com.rojas.library.shared.event;

import org.jspecify.annotations.Nullable;
import org.springframework.modulith.NamedInterface;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface AuditEvent{
        @Nullable UUID actorId();
        String actorUsername();
        String action();

        Instant timestamp();
        Map<String, Object> details();
}
