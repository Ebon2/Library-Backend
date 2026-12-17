package com.rojas.library.sales.application.port.in;

import lombok.NonNull;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.UUID;

public interface SaleBackendUseCase {
    void handlePayment(
            UUID uuid,
            @NonNull UUID id,
            UUID uuid1,
            String s,
            @NonNull BigDecimal total,
            @NonNull Currency currency
    );
}
