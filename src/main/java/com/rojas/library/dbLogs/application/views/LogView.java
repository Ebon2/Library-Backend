package com.rojas.library.dbLogs.application.views;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record LogView(
        long id,
        UUID actorId,
        String actorUsername,
        String action,
        Instant timestamp,
        Map<String, Object> details
) {
}
