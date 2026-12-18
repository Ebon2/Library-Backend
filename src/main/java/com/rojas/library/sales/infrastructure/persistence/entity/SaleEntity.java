package com.rojas.library.sales.infrastructure.persistence.entity;

import com.rojas.library.sales.domain.SaleStatus;
import jakarta.persistence.*;
import org.jspecify.annotations.NullUnmarked;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@NullUnmarked
@Table(name = "sales")
public class SaleEntity {

    @Id
    private UUID id;

    private UUID userId;

    private BigDecimal total;

    private String currency;

    private Instant timestamp;

    @Enumerated(EnumType.STRING)
    private SaleStatus status;

    private String externalTransactionId;

    public SaleEntity(
            final UUID id,
            final UUID userId,
            final BigDecimal total,
            final String currency,
            final Instant timestamp,
            final SaleStatus status,
            final String externalTransactionId
    ) {
        this.id                    = id;
        this.userId                = userId;
        this.total                 = total;
        this.currency              = currency;
        this.timestamp             = timestamp;
        this.status                = status;
        this.externalTransactionId = externalTransactionId;
    }

    @SuppressWarnings("unused")
    public SaleEntity() {}

    public UUID getId() {
        return id;
    }

    public void setId(final UUID id) {
        this.id = id;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(final UUID userId) {
        this.userId = userId;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(final BigDecimal total) {
        this.total = total;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(final String currency) {
        this.currency = currency;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(final Instant timestamp) {
        this.timestamp = timestamp;
    }

    public SaleStatus getStatus() {
        return status;
    }

    public void setStatus(final SaleStatus status) {
        this.status = status;
    }

    public String getExternalTransactionId() {
        return externalTransactionId;
    }
}