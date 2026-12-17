package com.rojas.library.dbLogs.application.port.out;

import com.rojas.library.dbLogs.domain.AuditLog;

import java.util.List;

public interface LogRepository {
    void save(AuditLog auditLog);

    List<AuditLog> getAll();
}
