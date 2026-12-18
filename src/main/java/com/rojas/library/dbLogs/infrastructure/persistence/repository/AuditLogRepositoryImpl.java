package com.rojas.library.dbLogs.infrastructure.persistence.repository;

import com.rojas.library.dbLogs.application.port.out.LogRepository;
import com.rojas.library.dbLogs.domain.AuditLog;
import com.rojas.library.dbLogs.infrastructure.persistence.entity.AuditLogEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AuditLogRepositoryImpl implements LogRepository {
    public AuditLogRepositoryImpl(final JpaAuditLogRepository jpaAuditLogRepository) {
        this.jpaAuditLogRepository = jpaAuditLogRepository;
    }

    private final JpaAuditLogRepository jpaAuditLogRepository;

    @Override
    public void save(AuditLog auditLog) {
        jpaAuditLogRepository.save(this.toEntity(auditLog));
    }

    @Override
    public List<AuditLog> getAll() {
        return jpaAuditLogRepository
                .findAll()
                .stream()
                .map(this::toDomain)
                .toList();
    }

    private AuditLogEntity toEntity(AuditLog auditLog) {
        return new AuditLogEntity(
                auditLog.id(),
                auditLog.actorId(),
                auditLog.actorUsername(),
                auditLog.action(),
                auditLog.timestamp(),
                auditLog.details()
        );
    }

    private AuditLog toDomain(AuditLogEntity auditLog) {
        return new AuditLog(
                auditLog.getId(),
                auditLog.getActorId(),
                auditLog.getActorUsername(),
                auditLog.getAction(),
                auditLog.getTimestamp(),
                auditLog.getDetails()
        );
    }
}
