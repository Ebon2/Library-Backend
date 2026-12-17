package com.rojas.library.dbLogs.infrastructure.message;

import com.rojas.library.dbLogs.application.port.in.LogUseCase;
import com.rojas.library.shared.event.AuditEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LogsEventHandler {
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
