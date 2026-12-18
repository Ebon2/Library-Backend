package com.rojas.library.sales.application.view;

import com.rojas.library.sales.domain.SaleStatus;
import com.rojas.library.sales.domain.cart.CartItem;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public record SaleView(

        UUID id,
        UUID userId,
        List<CartItemView> items,
        BigDecimal total,
        Currency currency,
        Instant timestamp,
        SaleStatus status
) {}
