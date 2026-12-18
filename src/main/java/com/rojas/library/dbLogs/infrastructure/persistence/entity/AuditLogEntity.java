package com.rojas.library.dbLogs.infrastructure.persistence.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.jspecify.annotations.NullUnmarked;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@Entity
<<<<<<< HEAD
@NullUnmarked
=======
@SuppressWarnings("unused")
>>>>>>> 14d6e2104eb7655cc7c3da0713d3bac8cbcb4fd8
@Table(name = "logs")
public class AuditLogEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "actor_id", nullable = false, updatable = false)
    private UUID actorId;

    @NotBlank
    @Column(name = "actor_username", nullable = false, updatable = false)
    private String actorUsername;

    @NotNull
    @Column(name = "action_type", nullable = false, updatable = false)
    private String action;

    @Column(name = "do_time", nullable = false, updatable = false)
    private Instant timestamp;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "details", columnDefinition = "jsonb", updatable = false)
    private Map<String, Object> details;

<<<<<<< HEAD
    @SuppressWarnings("unused")
=======
>>>>>>> 14d6e2104eb7655cc7c3da0713d3bac8cbcb4fd8
    protected AuditLogEntity() {
    }

    public AuditLogEntity(
            final Long id,
            final UUID actorId,
            final String actorUsername,
            final String action,
            final Instant timestamp,
            final Map<String, Object> details
    ) {
        this.id            = id;
        this.actorId       = actorId;
        this.actorUsername = actorUsername;
        this.action        = action;
        this.timestamp     = timestamp;
        this.details       = details;
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public UUID getActorId() {
        return actorId;
    }

    public void setActorId(final UUID actorId) {
        this.actorId = actorId;
    }

    public String getActorUsername() {
        return actorUsername;
    }

    public void setActorUsername(final String actorUsername) {
        this.actorUsername = actorUsername;
    }

    public String getAction() {
        return action;
    }

    public void setAction(final String action) {
        this.action = action;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(final Instant timestamp) {
        this.timestamp = timestamp;
    }

    public Map<String, Object> getDetails() {
        return details;
    }

    public void setDetails(final Map<String, Object> details) {
        this.details = details;
    }
}