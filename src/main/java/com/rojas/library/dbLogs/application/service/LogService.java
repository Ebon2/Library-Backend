package com.rojas.library.dbLogs.application.service;

import com.rojas.library.dbLogs.application.port.in.LogUseCase;
import com.rojas.library.dbLogs.application.port.out.LogRepository;
import com.rojas.library.dbLogs.application.views.LogView;
import com.rojas.library.dbLogs.domain.AuditLog;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.*;

@Service
@Transactional
public class LogService implements LogUseCase {

    private static final Logger log = LoggerFactory.getLogger(LogService.class);

    public LogService(final LogRepository logRepository) {
        this.logRepository = logRepository;
    }

    private final LogRepository logRepository;

    @Override
    public void registerLogEvent(
            @Nullable UUID actorId,
            String actorUsername,
            String action,
            Instant timestamp,
            Map<String, Object> details
    ) {
        try {
            var log = AuditLog.create(
                    actorId,
                    actorUsername,
                    action,
                    timestamp,
                    details
            );

            logRepository.save(log);
        } catch (Exception e) {
            log.error("Error al persistir evento de auditoría: ", e);
        }
    }

    @Override
    public List<LogView> getAll() {
        return this.logRepository
                .getAll()
                .stream()
                .map(this::toView)
                .toList();
    }

    @Override
    public List<LogView> findWithFilters(
            @Nullable UUID actorId,
            Set<String> auditActions
    ) {
        return this.getAll()
                .stream()
                .filter(e ->
                    (actorId == null || actorId.equals(e.actorId())) &&
                    (auditActions == null || auditActions.isEmpty() || auditActions.contains(e.action()))
                )
                .sorted(Comparator.comparing(LogView::timestamp).reversed())
                .toList();
    }


    private LogView toView(AuditLog auditLog) {
        return new LogView(
                auditLog.id(),
                auditLog.actorId(),
                auditLog.actorUsername(),
                auditLog.action(),
                auditLog.timestamp(),
                auditLog.details()
        );
    }

}
