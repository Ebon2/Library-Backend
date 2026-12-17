package com.rojas.library.sales.application.view;

import com.rojas.library.sales.domain.SaleStatus;
import com.rojas.library.sales.domain.cart.CartItem;
import lombok.NonNull;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public record SaleView(

        @NonNull UUID id,
        @NonNull UUID userId,
        @NonNull List<CartItemView> items,
        @NonNull BigDecimal total,
        @NonNull Currency currency,
        @NonNull Instant timestamp,
        @NonNull SaleStatus status
) {}
