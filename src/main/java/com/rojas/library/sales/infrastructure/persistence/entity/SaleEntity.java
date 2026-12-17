package com.rojas.library.sales.infrastructure.persistence.entity;

import com.rojas.library.sales.domain.SaleStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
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
}