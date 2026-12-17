package com.rojas.library.dbLogs.domain;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record AuditLog(
        Long id,
        UUID actorId,
        String actorUsername,
        String action,
        Instant timestamp,
        Map<String, Object> details

) {
    public static AuditLog create(
            UUID actorId,
            String actorUsername,
            String action,
            Instant timestamp,
            Map<String, Object> details
    ) {
        return new AuditLog(
                null, actorId, actorUsername, action, timestamp, details
        );
    }
}
