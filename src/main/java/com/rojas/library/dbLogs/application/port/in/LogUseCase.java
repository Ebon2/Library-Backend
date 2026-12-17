package com.rojas.library.dbLogs.application.port.in;

import com.rojas.library.dbLogs.application.views.LogView;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;


public interface LogUseCase {

    void registerLogEvent(
            UUID actorId, String actorUsername,
            String action, Instant timestamp, Map<String, Object> details
    );

    List<LogView> getAll();
    List<LogView> findWithFilters(
            UUID actorId,
            Set<String> auditAction
    );
}
