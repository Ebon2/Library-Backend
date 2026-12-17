package com.rojas.library.sales.application.view;

import java.math.BigDecimal;
import java.util.UUID;

public record CartItemView(
        UUID itemId,
        String itemName,
        BigDecimal price,
        int quantity
) {}
