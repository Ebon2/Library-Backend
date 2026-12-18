package com.rojas.library.dbLogs.infrastructure.message;

import com.rojas.library.dbLogs.application.port.in.LogUseCase;
import com.rojas.library.shared.event.AuditEvent;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
public class LogsEventHandler {
    public LogsEventHandler(final LogUseCase logUseCase) {
        this.logUseCase = logUseCase;
    }

    private final LogUseCase logUseCase;

    @ApplicationModuleListener
    public void on(AuditEvent e) {
        logUseCase.registerLogEvent(
                e.actorId(),
                e.actorUsername(),
                e.action(),
                e.timestamp(),
                e.details());
    }
}
