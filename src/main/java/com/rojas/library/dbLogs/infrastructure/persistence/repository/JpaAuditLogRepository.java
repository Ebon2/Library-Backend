package com.rojas.library.dbLogs.infrastructure.persistence.repository;

import com.rojas.library.dbLogs.infrastructure.persistence.entity.AuditLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaAuditLogRepository extends JpaRepository<AuditLogEntity, UUID> {}
